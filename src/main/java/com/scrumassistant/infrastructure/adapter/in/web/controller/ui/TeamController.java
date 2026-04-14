package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.TeamUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateTeamRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TeamDto;
import com.scrumassistant.infrastructure.adapter.in.web.mapper.TeamMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamUseCase teamUseCase;

    @GetMapping
    public List<TeamDto> findAll() {
        return teamUseCase.findAll().stream()
                .map(TeamMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public TeamDto findById(@PathVariable Long id) {
        return TeamMapper.toDto(teamUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<TeamDto> create(@Valid @RequestBody CreateTeamRequest request) {
        var team = teamUseCase.create(TeamMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(TeamMapper.toDto(team));
    }

    @PutMapping("/{id}")
    public TeamDto update(@PathVariable Long id, @Valid @RequestBody CreateTeamRequest request) {
        var team = teamUseCase.update(id, TeamMapper.toEntity(request));
        return TeamMapper.toDto(team);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        teamUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
