package com.scrumassistant.domain.port.in;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ReportUseCase {

    record DeveloperTimeReport(
            Long developerId,
            String developerName,
            long totalMinutes,
            BigDecimal occupation,
            List<TimeLogDetail> details
    ) {}

    record TimeLogDetail(
            String ticketKey,
            String summary,
            String requirement,
            String project,
            String deliveryMethod,
            long minutes
    ) {}

    record DeveloperDailyReport(
            Long developerId,
            String developerName,
            List<DailyTimeEntry> entries
    ) {}

    record DailyTimeEntry(
            String ticketKey,
            String summary,
            String project,
            String epic,
            String deliveryMethod,
            LocalDate date,
            long minutes
    ) {}

    List<DeveloperTimeReport> getTeamSprintReport(Long teamId, Long sprintId);

    DeveloperDailyReport getDeveloperSprintReport(Long developerId, Long sprintId);
}
