package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.Developer;

import java.util.List;
import java.util.Optional;

public interface DeveloperRepositoryPort {
    List<Developer> findAll();
    Optional<Developer> findById(Long id);
    List<Developer> findByTeamId(Long teamId);
    Developer save(Developer developer);
    void deleteById(Long id);
}
