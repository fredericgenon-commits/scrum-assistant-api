package com.scrumassistant.domain.port.in;

import java.util.List;
import java.util.Map;

public interface ReportUseCase {

    record DeveloperTimeReport(
            Long developerId,
            String developerName,
            long totalMinutes,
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

    List<DeveloperTimeReport> getTeamSprintReport(Long teamId, Long sprintId);
}
