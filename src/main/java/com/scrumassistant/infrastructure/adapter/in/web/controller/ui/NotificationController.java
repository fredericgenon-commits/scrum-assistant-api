package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.MissingHoursNotificationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ui/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final MissingHoursNotificationUseCase missingHoursNotificationUseCase;

    @PostMapping("/missing-hours")
    public Map<String, Object> triggerMissingHoursNotification(@RequestBody(required = false) TriggerRequest request) {
        if (request != null && request.teamId() != null) {
            boolean sent = missingHoursNotificationUseCase.notifyTeam(request.teamId());
            return Map.of("teamId", request.teamId(), "emailSent", sent);
        }
        int sent = missingHoursNotificationUseCase.notifyAllTeams();
        return Map.of("emailsSent", sent);
    }

    public record TriggerRequest(Long teamId) {}
}
