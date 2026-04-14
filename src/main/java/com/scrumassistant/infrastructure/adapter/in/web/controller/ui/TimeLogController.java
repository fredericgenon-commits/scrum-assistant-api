package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.TimeLogUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateTimeLogRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.TimeLogDto;
import com.scrumassistant.infrastructure.adapter.in.web.mapper.TimeLogMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/time-logs")
@RequiredArgsConstructor
public class TimeLogController {

    private final TimeLogUseCase timeLogUseCase;

    @GetMapping
    public List<TimeLogDto> findAll() {
        return timeLogUseCase.findAll().stream()
                .map(TimeLogMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public TimeLogDto findById(@PathVariable Long id) {
        return TimeLogMapper.toDto(timeLogUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<TimeLogDto> create(@Valid @RequestBody CreateTimeLogRequest request) {
        var timeLog = timeLogUseCase.create(TimeLogMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(TimeLogMapper.toDto(timeLog));
    }

    @PutMapping("/{id}")
    public TimeLogDto update(@PathVariable Long id, @Valid @RequestBody CreateTimeLogRequest request) {
        var timeLog = timeLogUseCase.update(id, TimeLogMapper.toEntity(request));
        return TimeLogMapper.toDto(timeLog);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        timeLogUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
