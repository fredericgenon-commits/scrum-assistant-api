package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.JiraTicket;

import java.util.List;

public interface JiraTicketUseCase {
    List<JiraTicket> findAll();
    JiraTicket findById(Long id);
    JiraTicket create(JiraTicket ticket);
    JiraTicket update(Long id, JiraTicket ticket);
    void delete(Long id);
}
