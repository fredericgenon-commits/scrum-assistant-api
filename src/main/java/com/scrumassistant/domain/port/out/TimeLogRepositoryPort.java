package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.TimeLog;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TimeLogRepositoryPort {
    List<TimeLog> findAll();
    Optional<TimeLog> findById(Long id);
    List<TimeLog> findByTeamIdAndSprintDates(Long teamId, LocalDate startDate, LocalDate endDate);
    TimeLog save(TimeLog timeLog);
    void deleteById(Long id);
}
