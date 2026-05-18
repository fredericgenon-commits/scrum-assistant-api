package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record DeveloperDto(
        Long id,
        String name,
        String displayName,
        String jiraKey,
        java.math.BigDecimal occupation,
        String email,
        Long teamId,
        String teamName
) {}
