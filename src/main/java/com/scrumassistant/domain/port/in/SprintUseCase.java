package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.Sprint;

import java.util.List;
import java.util.Optional;

public interface SprintUseCase {
    List<Sprint> findAll();
    Sprint findById(Long id);
    Optional<Sprint> findCurrentSprint();
    Sprint create(Sprint sprint);
    Sprint update(Long id, Sprint sprint);
    void delete(Long id);
}
