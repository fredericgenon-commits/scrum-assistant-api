package com.scrumassistant.infrastructure.adapter.out.persistence;

import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.domain.port.out.TimeLogRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.persistence.repository.JpaTimeLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TimeLogRepositoryAdapter implements TimeLogRepositoryPort {

    private final JpaTimeLogRepository jpaRepository;

    @Override
    public List<TimeLog> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<TimeLog> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<TimeLog> findByTeamIdAndSprintDates(Long teamId, LocalDateTime startDate, LocalDateTime endDate) {
        return jpaRepository.findByTeamIdAndDateRange(teamId, startDate.toLocalDate(), endDate.toLocalDate());
    }

    @Override
    public List<TimeLog> findByDeveloperIdAndDateRange(Long developerId, LocalDate startDate, LocalDate endDate) {
        return jpaRepository.findByDeveloperIdAndDateRange(developerId, startDate, endDate);
    }

    @Override
    public TimeLog save(TimeLog timeLog) {
        return jpaRepository.save(timeLog);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
