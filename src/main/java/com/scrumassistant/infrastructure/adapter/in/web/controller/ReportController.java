package com.scrumassistant.infrastructure.adapter.in.web.controller;

import com.scrumassistant.domain.port.in.ReportUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogDetailDto;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogReportDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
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
}
