package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.domain.port.in.ReportUseCase;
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
                            details
                    );
                })
                .toList();
    }
}
