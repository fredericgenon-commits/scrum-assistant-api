package com.scrumassistant.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTeamRequest(
        @NotBlank(message = "Team name is required")
        String name,
        Long scrumMasterId,
        Integer timeLogThreshold,
        String startHour
) {}
