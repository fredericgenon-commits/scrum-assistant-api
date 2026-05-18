package com.scrumassistant.infrastructure.adapter.in.scheduler;

import com.scrumassistant.domain.port.in.MissingHoursNotificationUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MissingHoursNotificationScheduler {

    private final MissingHoursNotificationUseCase missingHoursNotificationUseCase;

    @Scheduled(
            cron = "${notifications.missing-hours.cron}",
            zone = "${notifications.missing-hours.timezone}"
    )
    public void runDaily() {
        log.info("Triggering scheduled missing-hours notification");
        missingHoursNotificationUseCase.notifyAllTeams();
    }
}
