package com.scrumassistant.infrastructure.adapter.out.persistence;

import com.scrumassistant.domain.model.JiraTicket;
import com.scrumassistant.domain.port.out.JiraTicketRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.persistence.repository.JpaJiraTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JiraTicketRepositoryAdapter implements JiraTicketRepositoryPort {

    private final JpaJiraTicketRepository jpaRepository;

    @Override
    public List<JiraTicket> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<JiraTicket> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<JiraTicket> findByKey(String key) {
        return jpaRepository.findByKey(key);
    }

    @Override
    public JiraTicket save(JiraTicket ticket) {
        return jpaRepository.save(ticket);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
