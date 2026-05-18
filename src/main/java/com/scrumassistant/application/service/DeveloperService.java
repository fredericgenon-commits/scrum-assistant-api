package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.port.in.DeveloperUseCase;
import com.scrumassistant.domain.port.out.DeveloperRepositoryPort;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DeveloperService implements DeveloperUseCase {

    private final DeveloperRepositoryPort developerRepository;
    private final TeamRepositoryPort teamRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Developer> findAll() {
        return developerRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Developer findById(Long id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Developer", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Developer> findByTeamId(Long teamId) {
        return developerRepository.findByTeamId(teamId);
    }

    @Override
    public Developer create(Developer developer) {
        if (developer.getTeam() != null && developer.getTeam().getId() != null) {
            var team = teamRepository.findById(developer.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Team", developer.getTeam().getId()));
            developer.setTeam(team);
        }
        return developerRepository.save(developer);
    }

    @Override
    public Developer update(Long id, Developer developer) {
        var existing = findById(id);
        existing.setName(developer.getName());
        existing.setDisplayName(developer.getDisplayName());
        existing.setJiraKey(developer.getJiraKey());
        existing.setOccupation(developer.getOccupation());
        existing.setEmail(developer.getEmail());
        if (developer.getTeam() != null && developer.getTeam().getId() != null) {
            var team = teamRepository.findById(developer.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Team", developer.getTeam().getId()));
            existing.setTeam(team);
        } else {
            existing.setTeam(null);
        }
        return developerRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        developerRepository.deleteById(id);
    }
}
