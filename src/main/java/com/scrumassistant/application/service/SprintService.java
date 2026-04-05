package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.domain.port.in.SprintUseCase;
import com.scrumassistant.domain.port.out.SprintRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintService implements SprintUseCase {

    private final SprintRepositoryPort sprintRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Sprint> findAll() {
        return sprintRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Sprint findById(Long id) {
        return sprintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sprint", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Sprint> findCurrentSprint() {
        return sprintRepository.findByDate(LocalDate.now());
    }

    @Override
    public Sprint create(Sprint sprint) {
        return sprintRepository.save(sprint);
    }

    @Override
    public Sprint update(Long id, Sprint sprint) {
        var existing = findById(id);
        existing.setName(sprint.getName());
        existing.setStartDate(sprint.getStartDate());
        existing.setEndDate(sprint.getEndDate());
        return sprintRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        sprintRepository.deleteById(id);
    }
}
