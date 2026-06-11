package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateSprintRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.SprintDto;

public final class SprintMapper {

    private SprintMapper() {}

    public static SprintDto toDto(Sprint sprint) {
        return new SprintDto(
                sprint.getId(),
                sprint.getName(),
                sprint.getStartDate(),
                sprint.getEndDate(),
                sprint.getVelocity(),
                sprint.getTeam() != null ? sprint.getTeam().getId() : null,
                sprint.getTeam() != null ? sprint.getTeam().getName() : null
        );
    }

    public static Sprint toEntity(CreateSprintRequest request) {
        var builder = Sprint.builder()
                .name(request.name())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .velocity(request.velocity());
        if (request.teamId() != null) {
            builder.team(Team.builder().id(request.teamId()).build());
        }
        return builder.build();
    }
}
