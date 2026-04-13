package com.scrumassistant.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateTimeLogRequest(
        @NotNull(message = "Developer ID is required")
        Long developerId,
        @NotNull(message = "Jira Ticket ID is required")
        Long jiraTicketId,
        @NotNull(message = "Logged date is required")
        String loggedDate,
        @NotNull(message = "Time spent is required")
        @Positive(message = "Time spent must be positive")
        Long timeSpentMinutes
) {}
