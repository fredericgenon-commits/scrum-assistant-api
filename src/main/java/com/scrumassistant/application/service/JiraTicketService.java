package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.JiraTicket;
import com.scrumassistant.domain.port.in.JiraTicketUseCase;
import com.scrumassistant.domain.port.out.JiraTicketRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JiraTicketService implements JiraTicketUseCase {

    private final JiraTicketRepositoryPort ticketRepository;

    @Override
    @Transactional(readOnly = true)
    public List<JiraTicket> findAll() {
        return ticketRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public JiraTicket findById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("JiraTicket", id));
    }

    @Override
    public JiraTicket create(JiraTicket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public JiraTicket update(Long id, JiraTicket ticket) {
        var existing = findById(id);
        existing.setKey(ticket.getKey());
        existing.setSummary(ticket.getSummary());
        existing.setRequirement(ticket.getRequirement());
        existing.setDeliveryMethod(ticket.getDeliveryMethod());
        existing.setProject(ticket.getProject());
        return ticketRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        ticketRepository.deleteById(id);
    }
}
