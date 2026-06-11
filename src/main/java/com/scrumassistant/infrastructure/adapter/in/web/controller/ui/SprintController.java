package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.SprintUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.SprintDto;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateSprintRequest;
import com.scrumassistant.infrastructure.adapter.in.web.mapper.SprintMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/sprints")
@RequiredArgsConstructor
public class SprintController {

    private final SprintUseCase sprintUseCase;

    @GetMapping
    public List<SprintDto> findAll() {
        return sprintUseCase.findAll().stream()
                .map(SprintMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public SprintDto findById(@PathVariable Long id) {
        return SprintMapper.toDto(sprintUseCase.findById(id));
    }

    @GetMapping("/current")
    public ResponseEntity<SprintDto> findCurrentSprint() {
        return sprintUseCase.findCurrentSprint()
                .map(sprint -> ResponseEntity.ok(SprintMapper.toDto(sprint)))
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/team/{teamId}")
    public List<SprintDto> findByTeamId(@PathVariable Long teamId) {
        return sprintUseCase.findByTeamId(teamId).stream()
                .map(SprintMapper::toDto)
                .toList();
    }

    @PostMapping
    public ResponseEntity<SprintDto> create(@Valid @RequestBody CreateSprintRequest request) {
        var sprint = sprintUseCase.create(SprintMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(SprintMapper.toDto(sprint));
    }

    @PostMapping("/batch")
    public ResponseEntity<List<SprintDto>> createBatch(@Valid @RequestBody List<CreateSprintRequest> requests) {
        var sprints = requests.stream().map(SprintMapper::toEntity).toList();
        var saved = sprintUseCase.createAll(sprints);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saved.stream().map(SprintMapper::toDto).toList());
    }

    @PutMapping("/{id}")
    public SprintDto update(@PathVariable Long id, @Valid @RequestBody CreateSprintRequest request) {
        var sprint = sprintUseCase.update(id, SprintMapper.toEntity(request));
        return SprintMapper.toDto(sprint);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sprintUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
