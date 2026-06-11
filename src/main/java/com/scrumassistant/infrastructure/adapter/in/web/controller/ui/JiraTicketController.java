package com.scrumassistant.infrastructure.adapter.in.web.controller.ui;

import com.scrumassistant.domain.port.in.JiraTicketUseCase;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateJiraTicketRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.JiraTicketDto;
import com.scrumassistant.infrastructure.adapter.in.web.mapper.JiraTicketMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ui/jira-tickets")
@RequiredArgsConstructor
public class JiraTicketController {

    private final JiraTicketUseCase jiraTicketUseCase;

    @GetMapping
    public List<JiraTicketDto> findAll() {
        return jiraTicketUseCase.findAll().stream()
                .map(JiraTicketMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public JiraTicketDto findById(@PathVariable Long id) {
        return JiraTicketMapper.toDto(jiraTicketUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<JiraTicketDto> create(@Valid @RequestBody CreateJiraTicketRequest request) {
        var ticket = jiraTicketUseCase.create(JiraTicketMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(JiraTicketMapper.toDto(ticket));
    }

    @PutMapping("/{id}")
    public JiraTicketDto update(@PathVariable Long id, @Valid @RequestBody CreateJiraTicketRequest request) {
        var ticket = jiraTicketUseCase.update(id, JiraTicketMapper.toEntity(request));
        return JiraTicketMapper.toDto(ticket);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jiraTicketUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
