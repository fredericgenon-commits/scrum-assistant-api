package com.scrumassistant.infrastructure.adapter.in.web.dto;

public record TeamDto(
        Long id,
        String name,
        Long scrumMasterId,
        String scrumMasterName,
        Integer timeLogThreshold,
        String startHour
) {}
