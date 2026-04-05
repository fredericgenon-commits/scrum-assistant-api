package com.scrumassistant.infrastructure.adapter.out.persistence.repository;

import com.scrumassistant.domain.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaDeveloperRepository extends JpaRepository<Developer, Long> {
    List<Developer> findByTeamId(Long teamId);
}
