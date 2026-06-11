package com.scrumassistant.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "teams")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "scrum_master_id")
    private Developer scrumMaster;

    @Column(name = "time_log_threshold")
    private Integer timeLogThreshold;

    @Column(name = "start_hour")
    private LocalTime startHour;
}

