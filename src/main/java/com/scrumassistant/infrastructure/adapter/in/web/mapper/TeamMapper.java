package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateTeamRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TeamDto;

public final class TeamMapper {

    private TeamMapper() {}

    public static TeamDto toDto(Team team) {
        return new TeamDto(
                team.getId(),
                team.getName(),
                team.getScrumMaster() != null ? team.getScrumMaster().getId() : null,
                team.getScrumMaster() != null ? team.getScrumMaster().getDisplayName() : null,
                team.getTimeLogThreshold()
        );
    }

    public static Team toEntity(CreateTeamRequest request) {
        var team = Team.builder()
                .name(request.name())
                .timeLogThreshold(request.timeLogThreshold())
                .build();
        if (request.scrumMasterId() != null) {
            team.setScrumMaster(Developer.builder().id(request.scrumMasterId()).build());
        }
        return team;
    }
}
