package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record TimeLogDetailDto(
        String ticketKey,
        String summary,
        String requirement,
        String project,
        String deliveryMethod,
        long minutes
) {}
