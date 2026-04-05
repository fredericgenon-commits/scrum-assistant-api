package com.scrumassistant.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jira_tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JiraTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_key", nullable = false, unique = true)
    private String key;

    private String summary;

    private String requirement;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_method")
    private DeliveryMethod deliveryMethod;

    private String project;

    @OneToMany(mappedBy = "jiraTicket", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    private List<TimeLog> timeLogs = new ArrayList<>();
}
