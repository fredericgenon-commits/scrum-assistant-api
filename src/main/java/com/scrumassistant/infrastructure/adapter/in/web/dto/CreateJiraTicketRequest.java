package com.scrumassistant.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateJiraTicketRequest(
        @NotBlank(message = "Ticket key is required")
        String key,
        String summary,
        String requirement,
        String deliveryMethod,
        String project
) {}
