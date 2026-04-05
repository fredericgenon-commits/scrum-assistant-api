package com.scrumassistant.infrastructure.adapter.out.persistence;

import com.scrumassistant.domain.model.Team;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.persistence.repository.JpaTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TeamRepositoryAdapter implements TeamRepositoryPort {

    private final JpaTeamRepository jpaRepository;

    @Override
    public List<Team> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<Team> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Team save(Team team) {
        return jpaRepository.save(team);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
