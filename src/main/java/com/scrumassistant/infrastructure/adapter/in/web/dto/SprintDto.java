package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.time.LocalDateTime;

public record SprintDto(
        Long id,
        String name,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Integer velocity,
        Long teamId,
        String teamName
) {}
