package com.scrumassistant.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Duration;
import java.time.LocalDate;

@Entity
@Table(name = "time_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "developer_id", nullable = false)
    private Developer developer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jira_ticket_id", nullable = false)
    @ToString.Exclude
    private JiraTicket jiraTicket;

    @Column(name = "logged_date", nullable = false)
    private LocalDate loggedDate;

    @Column(name = "time_spent_minutes", nullable = false)
    private Long timeSpentMinutes;

    public Duration getTimeSpent() {
        return Duration.ofMinutes(timeSpentMinutes);
    }

    public void setTimeSpent(Duration duration) {
        this.timeSpentMinutes = duration.toMinutes();
    }
}
