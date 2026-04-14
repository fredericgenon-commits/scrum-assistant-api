package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;
import java.util.List;

public record
TimeLogReportDto(
        Long developerId,
        String developerName,
        long totalMinutes,
        BigDecimal occupation,
        List<TimeLogDetailDto> details
) {}
