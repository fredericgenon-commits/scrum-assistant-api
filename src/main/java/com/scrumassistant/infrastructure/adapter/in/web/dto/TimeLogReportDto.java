package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.util.List;

public record
TimeLogReportDto(
        Long developerId,
        String developerName,
        long totalMinutes,
        List<TimeLogDetailDto> details
) {}
