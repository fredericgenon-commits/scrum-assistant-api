package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface JpaSprintRepository extends JpaRepository<Sprint, Long> {

    @Query("SELECT s FROM Sprint s WHERE s.startDate <= :date AND s.endDate >= :date")
    Optional<Sprint> findByDate(@Param("date") LocalDate date);
}
