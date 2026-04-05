package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.Team;

import java.util.List;

public interface TeamUseCase {
    List<Team> findAll();
    Team findById(Long id);
    Team create(Team team);
    Team update(Long id, Team team);
    void delete(Long id);
}
