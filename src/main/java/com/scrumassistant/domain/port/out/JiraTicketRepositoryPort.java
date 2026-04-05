package com.scrumassistant.domain.port.out;

import com.scrumassistant.domain.model.JiraTicket;

import java.util.List;
import java.util.Optional;

public interface JiraTicketRepositoryPort {
    List<JiraTicket> findAll();
    Optional<JiraTicket> findById(Long id);
    Optional<JiraTicket> findByKey(String key);
    JiraTicket save(JiraTicket ticket);
    void deleteById(Long id);
}
