package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.Sprint;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SprintRepositoryPort {
    List<Sprint> findAll();
    Optional<Sprint> findById(Long id);
    Optional<Sprint> findByDate(LocalDateTime dateTime);
    List<Sprint> findByTeamId(Long teamId);
    Sprint save(Sprint sprint);
    void deleteById(Long id);
}
