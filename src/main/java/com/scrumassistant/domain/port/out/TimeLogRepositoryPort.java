package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.TimeLog;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TimeLogRepositoryPort {
    List<TimeLog> findAll();
    Optional<TimeLog> findById(Long id);
    List<TimeLog> findByTeamIdAndSprintDates(Long teamId, LocalDateTime startDate, LocalDateTime endDate);
    TimeLog save(TimeLog timeLog);
    void deleteById(Long id);
}
