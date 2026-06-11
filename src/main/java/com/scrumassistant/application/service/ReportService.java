package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.DeliveryMethod;
import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.domain.port.in.ReportUseCase;
import com.scrumassistant.domain.port.out.DeveloperRepositoryPort;
import com.scrumassistant.domain.port.out.SprintRepositoryPort;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import com.scrumassistant.domain.port.out.TimeLogRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportService implements ReportUseCase {

    private final TimeLogRepositoryPort timeLogRepository;
    private final SprintRepositoryPort sprintRepository;
    private final TeamRepositoryPort teamRepository;
    private final DeveloperRepositoryPort developerRepository;

    @Override
    public List<DeveloperTimeReport> getTeamSprintReport(Long teamId, Long sprintId) {
        var team = teamRepository.findById(teamId)
                .orElseThrow(() -> new EntityNotFoundException("Team", teamId));
        var sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint", sprintId));

        List<TimeLog> timeLogs = timeLogRepository.findByTeamIdAndSprintDates(
                teamId, sprint.getStartDate(), sprint.getEndDate());

        Map<Long, List<TimeLog>> byDeveloper = timeLogs.stream()
                .collect(Collectors.groupingBy(tl -> tl.getDeveloper().getId()));

        return byDeveloper.entrySet().stream()
                .map(entry -> {
                    var devLogs = entry.getValue();
                    var developer = devLogs.getFirst().getDeveloper();
                    long totalMinutes = devLogs.stream()
                            .mapToLong(TimeLog::getTimeSpentMinutes)
                            .sum();

                    List<TimeLogDetail> details = devLogs.stream()
                            .map(tl -> new TimeLogDetail(
                                    tl.getJiraTicket().getKey(),
                                    tl.getJiraTicket().getSummary(),
                                    tl.getJiraTicket().getRequirement(),
                                    tl.getJiraTicket().getProject(),
                                    tl.getJiraTicket().getDeliveryMethod() != null
                                            ? tl.getJiraTicket().getDeliveryMethod().name()
                                            : null,
                                    tl.getTimeSpentMinutes()
                            ))
                            .toList();

                    return new DeveloperTimeReport(
                            developer.getId(),
                            developer.getDisplayName() != null ? developer.getDisplayName() : developer.getName(),
                            totalMinutes,
                            developer.getOccupation(),
                            details
                    );
                })
                .toList();
    }

    @Override
    public DeveloperDailyReport getDeveloperSprintReport(Long developerId, Long sprintId) {
        var developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new EntityNotFoundException("Developer", developerId));
        var sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint", sprintId));

        List<TimeLog> timeLogs = timeLogRepository.findByDeveloperIdAndDateRange(
                developerId, sprint.getStartDate().toLocalDate(), sprint.getEndDate().toLocalDate());

        List<DailyTimeEntry> entries = timeLogs.stream()
                .map(tl -> {
                    var ticket = tl.getJiraTicket();
                    String project;
                    String epic;
                    if (ticket.getDeliveryMethod() == DeliveryMethod.IMPROVEMENT) {
                        project = "Improvement";
                        epic = ticket.getRequirement();
                    } else if (ticket.getDeliveryMethod() == DeliveryMethod.IT) {
                        project = "IT";
                        epic = ticket.getRequirement();
                    } else {
                        project = ticket.getProject();
                        epic = ticket.getRequirement();
                    }
                    return new DailyTimeEntry(
                            ticket.getKey(),
                            ticket.getSummary(),
                            project,
                            epic,
                            ticket.getDeliveryMethod() != null ? ticket.getDeliveryMethod().name() : null,
                            tl.getLoggedDate(),
                            tl.getTimeSpentMinutes()
                    );
                })
                .toList();

        String name = developer.getDisplayName() != null ? developer.getDisplayName() : developer.getName();
        return new DeveloperDailyReport(developerId, name, entries);
    }
}
