package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.JiraTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaJiraTicketRepository extends JpaRepository<JiraTicket, Long> {
    Optional<JiraTicket> findByKey(String key);
}
