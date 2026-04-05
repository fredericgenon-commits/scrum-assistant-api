package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.model.JiraTicket;
import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateTimeLogRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogDto;

public final class TimeLogMapper {

    private TimeLogMapper() {}

    public static TimeLogDto toDto(TimeLog timeLog) {
        return new TimeLogDto(
                timeLog.getId(),
                timeLog.getDeveloper() != null ? timeLog.getDeveloper().getId() : null,
                timeLog.getDeveloper() != null ? timeLog.getDeveloper().getDisplayName() : null,
                timeLog.getJiraTicket() != null ? timeLog.getJiraTicket().getId() : null,
                timeLog.getJiraTicket() != null ? timeLog.getJiraTicket().getKey() : null,
                timeLog.getTimeSpentMinutes()
        );
    }

    public static TimeLog toEntity(CreateTimeLogRequest request) {
        return TimeLog.builder()
                .developer(Developer.builder().id(request.developerId()).build())
                .jiraTicket(JiraTicket.builder().id(request.jiraTicketId()).build())
                .timeSpentMinutes(request.timeSpentMinutes())
                .build();
    }
}
