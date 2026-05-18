package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateDeveloperRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.DeveloperDto;

public final class DeveloperMapper {

    private DeveloperMapper() {}

    public static DeveloperDto toDto(Developer developer) {
        return new DeveloperDto(
                developer.getId(),
                developer.getName(),
                developer.getDisplayName(),
                developer.getJiraKey(),
                developer.getOccupation(),
                developer.getEmail(),
                developer.getTeam() != null ? developer.getTeam().getId() : null,
                developer.getTeam() != null ? developer.getTeam().getName() : null
        );
    }

    public static Developer toEntity(CreateDeveloperRequest request) {
        var developer = Developer.builder()
                .name(request.name())
                .displayName(request.displayName())
                .jiraKey(request.jiraKey())
                .occupation(request.occupation())
                .email(request.email())
                .build();
        if (request.teamId() != null) {
            developer.setTeam(Team.builder().id(request.teamId()).build());
        }
        return developer;
    }
}
