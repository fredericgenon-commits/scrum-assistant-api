package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.util.List;

public record DeveloperDailyReportDto(
        Long developerId,
        String developerName,
        List<DailyTimeEntryDto> entries
) {}
