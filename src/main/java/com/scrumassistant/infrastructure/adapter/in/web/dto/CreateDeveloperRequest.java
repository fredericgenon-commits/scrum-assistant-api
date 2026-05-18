package com.scrumassistant.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateDeveloperRequest(
        @NotBlank(message = "Developer name is required")
        String name,
        String displayName,
        String jiraKey,
        java.math.BigDecimal occupation,
        @Email(message = "Email must be valid")
        String email,
        Long teamId
) {}
