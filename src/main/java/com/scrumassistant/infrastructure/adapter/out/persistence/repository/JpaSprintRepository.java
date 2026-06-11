package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface JpaSprintRepository extends JpaRepository<Sprint, Long> {

    @Query("SELECT s FROM Sprint s WHERE s.startDate <= :dateTime AND s.endDate > :dateTime")
    Optional<Sprint> findByDate(@Param("dateTime") LocalDateTime dateTime);

    @Query("SELECT s FROM Sprint s WHERE s.team.id = :teamId ORDER BY s.startDate DESC")
    List<Sprint> findByTeamId(@Param("teamId") Long teamId);
}
