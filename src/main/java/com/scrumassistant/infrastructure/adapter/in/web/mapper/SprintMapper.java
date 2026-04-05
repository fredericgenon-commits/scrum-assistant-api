package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateSprintRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.SprintDto;

public final class SprintMapper {

    private SprintMapper() {}

    public static SprintDto toDto(Sprint sprint) {
        return new SprintDto(
                sprint.getId(),
                sprint.getName(),
                sprint.getStartDate(),
                sprint.getEndDate()
        );
    }

    public static Sprint toEntity(CreateSprintRequest request) {
        return Sprint.builder()
                .name(request.name())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .build();
    }
}
