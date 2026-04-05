package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.Developer;

import java.util.List;

public interface DeveloperUseCase {
    List<Developer> findAll();
    Developer findById(Long id);
    List<Developer> findByTeamId(Long teamId);
    Developer create(Developer developer);
    Developer update(Long id, Developer developer);
    void delete(Long id);
}
