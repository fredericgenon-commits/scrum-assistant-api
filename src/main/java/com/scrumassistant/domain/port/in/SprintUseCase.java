package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.Sprint;

import java.util.List;
import java.util.Optional;

public interface SprintUseCase {
    List<Sprint> findAll();
    Sprint findById(Long id);
    Optional<Sprint> findCurrentSprint();
    List<Sprint> findByTeamId(Long teamId);
    Sprint create(Sprint sprint);
    List<Sprint> createAll(List<Sprint> sprints);
    Sprint update(Long id, Sprint sprint);
    void delete(Long id);
}
