package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record DeveloperDto(
        Long id,
        String name,
        String displayName,
        String jiraKey,
        Long teamId,
        String teamName
) {}
