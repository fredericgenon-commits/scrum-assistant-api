package com.scrumassistant.domain.port.in;

public interface MissingHoursNotificationUseCase {

    int notifyAllTeams();

    boolean notifyTeam(Long teamId);
}
