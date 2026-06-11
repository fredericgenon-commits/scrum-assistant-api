package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.domain.port.in.TeamUseCase;
import com.scrumassistant.domain.port.out.DeveloperRepositoryPort;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeamService implements TeamUseCase {

    private final TeamRepositoryPort teamRepository;
    private final DeveloperRepositoryPort developerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Team> findAll() {
        return teamRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Team findById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Team", id));
    }

    @Override
    public Team create(Team team) {
        if (team.getScrumMaster() != null && team.getScrumMaster().getId() != null) {
            var scrumMaster = developerRepository.findById(team.getScrumMaster().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Developer", team.getScrumMaster().getId()));
            team.setScrumMaster(scrumMaster);
        }
        return teamRepository.save(team);
    }

    @Override
    public Team update(Long id, Team team) {
        var existing = findById(id);
        existing.setName(team.getName());
        existing.setTimeLogThreshold(team.getTimeLogThreshold());
        existing.setStartHour(team.getStartHour());
        if (team.getScrumMaster() != null && team.getScrumMaster().getId() != null) {
            var scrumMaster = developerRepository.findById(team.getScrumMaster().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Developer", team.getScrumMaster().getId()));
            existing.setScrumMaster(scrumMaster);
        } else {
            existing.setScrumMaster(null);
        }
        return teamRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        teamRepository.deleteById(id);
    }
}
