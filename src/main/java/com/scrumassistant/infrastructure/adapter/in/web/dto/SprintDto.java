package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.time.LocalDate;

public record SprintDto(
        Long id,
        String name,
        LocalDate startDate,
        LocalDate endDate
) {}
