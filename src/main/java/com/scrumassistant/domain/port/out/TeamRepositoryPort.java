package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.Team;

import java.util.List;
import java.util.Optional;

public interface TeamRepositoryPort {
    List<Team> findAll();
    Optional<Team> findById(Long id);
    Team save(Team team);
    void deleteById(Long id);
}
