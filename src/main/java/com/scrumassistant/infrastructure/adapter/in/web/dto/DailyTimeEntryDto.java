package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record DailyTimeEntryDto(
        String ticketKey,
        String summary,
        String project,
        String epic,
        String deliveryMethod,
        String date,
        long minutes
) {}
