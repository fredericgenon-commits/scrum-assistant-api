package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record TimeLogDto(
        Long id,
        Long developerId,
        String developerName,
        Long jiraTicketId,
        String jiraTicketKey,
        Long timeSpentMinutes
) {}
