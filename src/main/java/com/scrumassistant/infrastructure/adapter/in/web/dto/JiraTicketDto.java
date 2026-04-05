package com.scrumassistant.infrastructure.adapter.in.web.dto;

import java.util.List;

public record JiraTicketDto(
        Long id,
        String key,
        String summary,
        String requirement,
        String deliveryMethod,
        String project,
        List<TimeLogDto> timeLogs
) {}
