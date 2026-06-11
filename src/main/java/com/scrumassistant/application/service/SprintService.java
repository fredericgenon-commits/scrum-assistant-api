package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.domain.port.in.SprintUseCase;
import com.scrumassistant.domain.port.out.SprintRepositoryPort;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintService implements SprintUseCase {

    private final SprintRepositoryPort sprintRepository;
    private final TeamRepositoryPort teamRepository;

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
        return sprintRepository.findByDate(LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sprint> findByTeamId(Long teamId) {
        return sprintRepository.findByTeamId(teamId);
    }

    @Override
    public Sprint create(Sprint sprint) {
        resolveTeam(sprint);
        return sprintRepository.save(sprint);
    }

    @Override
    public List<Sprint> createAll(List<Sprint> sprints) {
        List<Sprint> saved = new ArrayList<>();
        for (Sprint sprint : sprints) {
            resolveTeam(sprint);
            saved.add(sprintRepository.save(sprint));
        }
        return saved;
    }

    @Override
    public Sprint update(Long id, Sprint sprint) {
        var existing = findById(id);
        existing.setName(sprint.getName());
        existing.setStartDate(sprint.getStartDate());
        existing.setEndDate(sprint.getEndDate());
        existing.setVelocity(sprint.getVelocity());
        if (sprint.getTeam() != null && sprint.getTeam().getId() != null) {
            var team = teamRepository.findById(sprint.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Team", sprint.getTeam().getId()));
            existing.setTeam(team);
        }
        return sprintRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        sprintRepository.deleteById(id);
    }

    private void resolveTeam(Sprint sprint) {
        if (sprint.getTeam() != null && sprint.getTeam().getId() != null) {
            var team = teamRepository.findById(sprint.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Team", sprint.getTeam().getId()));
            sprint.setTeam(team);
        }
    }
}
