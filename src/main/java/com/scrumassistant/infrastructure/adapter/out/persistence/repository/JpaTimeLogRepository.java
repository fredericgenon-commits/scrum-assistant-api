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
           "WHERE d.team.id = :teamId " +
           "AND tl.loggedDate >= :startDate AND tl.loggedDate < :endDate")
    List<TimeLog> findByTeamIdAndDateRange(
            @Param("teamId") Long teamId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Query("SELECT tl FROM TimeLog tl " +
           "JOIN FETCH tl.developer d " +
           "JOIN FETCH tl.jiraTicket jt " +
           "WHERE tl.developer.id = :developerId " +
           "AND tl.loggedDate >= :startDate AND tl.loggedDate < :endDate")
    List<TimeLog> findByDeveloperIdAndDateRange(
            @Param("developerId") Long developerId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
}
