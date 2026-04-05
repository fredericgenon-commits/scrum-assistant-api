package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface JpaTimeLogRepository extends JpaRepository<TimeLog, Long> {

    @Query("SELECT tl FROM TimeLog tl " +
           "JOIN FETCH tl.developer d " +
           "JOIN FETCH tl.jiraTicket jt " +
           "WHERE d.team.id = :teamId")
    List<TimeLog> findByTeamId(@Param("teamId") Long teamId);

    @Query("SELECT tl FROM TimeLog tl " +
           "JOIN FETCH tl.developer d " +
           "JOIN FETCH tl.jiraTicket jt " +
           "WHERE d.team.id = :teamId")
    List<TimeLog> findByTeamIdAndSprintDates(
            @Param("teamId") Long teamId);
}
