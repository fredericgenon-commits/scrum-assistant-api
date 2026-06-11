package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateTeamRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TeamDto;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public final class TeamMapper {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    private TeamMapper() {}

    public static TeamDto toDto(Team team) {
        return new TeamDto(
                team.getId(),
                team.getName(),
                team.getScrumMaster() != null ? team.getScrumMaster().getId() : null,
                team.getScrumMaster() != null ? team.getScrumMaster().getDisplayName() : null,
                team.getTimeLogThreshold(),
                team.getStartHour() != null ? team.getStartHour().format(TIME_FMT) : null
        );
    }

    public static Team toEntity(CreateTeamRequest request) {
        var team = Team.builder()
                .name(request.name())
                .timeLogThreshold(request.timeLogThreshold())
                .startHour(request.startHour() != null ? LocalTime.parse(request.startHour(), TIME_FMT) : null)
                .build();
        if (request.scrumMasterId() != null) {
            team.setScrumMaster(Developer.builder().id(request.scrumMasterId()).build());
        }
        return team;
    }
}
