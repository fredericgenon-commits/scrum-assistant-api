package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.DeveloperUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateDeveloperRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.DeveloperDto;
import com.scrumassistant.infrastructure.adapter.in.web.mapper.DeveloperMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/developers")
@RequiredArgsConstructor
public class DeveloperController {

    private final DeveloperUseCase developerUseCase;

    @GetMapping
    public List<DeveloperDto> findAll() {
        return developerUseCase.findAll().stream()
                .map(DeveloperMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public DeveloperDto findById(@PathVariable Long id) {
        return DeveloperMapper.toDto(developerUseCase.findById(id));
    }

    @GetMapping("/team/{teamId}")
    public List<DeveloperDto> findByTeamId(@PathVariable Long teamId) {
        return developerUseCase.findByTeamId(teamId).stream()
                .map(DeveloperMapper::toDto)
                .toList();
    }

    @PostMapping
    public ResponseEntity<DeveloperDto> create(@Valid @RequestBody CreateDeveloperRequest request) {
        var developer = developerUseCase.create(DeveloperMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(DeveloperMapper.toDto(developer));
    }

    @PutMapping("/{id}")
    public DeveloperDto update(@PathVariable Long id, @Valid @RequestBody CreateDeveloperRequest request) {
        var developer = developerUseCase.update(id, DeveloperMapper.toEntity(request));
        return DeveloperMapper.toDto(developer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        developerUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
