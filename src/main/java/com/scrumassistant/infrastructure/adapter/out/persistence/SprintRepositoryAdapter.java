package com.scrumassistant.infrastructure.adapter.out.persistence;

import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.domain.port.out.SprintRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.persistence.repository.JpaSprintRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SprintRepositoryAdapter implements SprintRepositoryPort {

    private final JpaSprintRepository jpaRepository;

    @Override
    public List<Sprint> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<Sprint> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Sprint> findByDate(LocalDate date) {
        return jpaRepository.findByDate(date);
    }

    @Override
    public Sprint save(Sprint sprint) {
        return jpaRepository.save(sprint);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
