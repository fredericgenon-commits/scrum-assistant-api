package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaTeamRepository extends JpaRepository<Team, Long> {
}
