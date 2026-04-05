package com.scrumassistant.infrastructure.adapter.out.persistence;

import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.port.out.DeveloperRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.persistence.repository.JpaDeveloperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DeveloperRepositoryAdapter implements DeveloperRepositoryPort {

    private final JpaDeveloperRepository jpaRepository;

    @Override
    public List<Developer> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<Developer> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Developer> findByTeamId(Long teamId) {
        return jpaRepository.findByTeamId(teamId);
    }

    @Override
    public Developer save(Developer developer) {
        return jpaRepository.save(developer);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
