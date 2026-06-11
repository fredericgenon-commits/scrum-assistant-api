package com.scrumassistant.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "notifications.missing-hours")
@Data
public class NotificationProperties {

    private String from;
    private String cron;
    private String timezone;
    private int baseDailyHours = 8;
}
