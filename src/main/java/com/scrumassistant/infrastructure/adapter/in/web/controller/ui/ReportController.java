package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.ReportUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.DailyTimeEntryDto;
import com.scrumassistant.infrastructure.adapter.in.web.dto.DeveloperDailyReportDto;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogDetailDto;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogReportDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportUseCase reportUseCase;

    @GetMapping("/team/{teamId}/sprint/{sprintId}")
    public List<TimeLogReportDto> getTeamSprintReport(
            @PathVariable Long teamId,
            @PathVariable Long sprintId) {

        return reportUseCase.getTeamSprintReport(teamId, sprintId).stream()
                .map(report -> new TimeLogReportDto(
                        report.developerId(),
                        report.developerName(),
                        report.totalMinutes(),
                        report.occupation(),
                        report.details().stream()
                                .map(d -> new TimeLogDetailDto(
                                        d.ticketKey(),
                                        d.summary(),
                                        d.requirement(),
                                        d.project(),
                                        d.deliveryMethod(),
                                        d.minutes()
                                ))
                                .toList()
                ))
                .toList();
    }

    @GetMapping("/developer/{developerId}/sprint/{sprintId}")
    public DeveloperDailyReportDto getDeveloperSprintReport(
            @PathVariable Long developerId,
            @PathVariable Long sprintId) {

        var report = reportUseCase.getDeveloperSprintReport(developerId, sprintId);
        return new DeveloperDailyReportDto(
                report.developerId(),
                report.developerName(),
                report.entries().stream()
                        .map(e -> new DailyTimeEntryDto(
                                e.ticketKey(),
                                e.summary(),
                                e.project(),
                                e.epic(),
                                e.deliveryMethod(),
                                e.date().toString(),
                                e.minutes()
                        ))
                        .toList()
        );
    }
}
