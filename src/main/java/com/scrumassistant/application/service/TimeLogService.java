package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.domain.port.in.TimeLogUseCase;
import com.scrumassistant.domain.port.out.DeveloperRepositoryPort;
import com.scrumassistant.domain.port.out.JiraTicketRepositoryPort;
import com.scrumassistant.domain.port.out.TimeLogRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TimeLogService implements TimeLogUseCase {

    private final TimeLogRepositoryPort timeLogRepository;
    private final DeveloperRepositoryPort developerRepository;
    private final JiraTicketRepositoryPort ticketRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TimeLog> findAll() {
        return timeLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TimeLog findById(Long id) {
        return timeLogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TimeLog", id));
    }

    @Override
    public TimeLog create(TimeLog timeLog) {
        var developer = developerRepository.findById(timeLog.getDeveloper().getId())
                .orElseThrow(() -> new EntityNotFoundException("Developer", timeLog.getDeveloper().getId()));
        var ticket = ticketRepository.findById(timeLog.getJiraTicket().getId())
                .orElseThrow(() -> new EntityNotFoundException("JiraTicket", timeLog.getJiraTicket().getId()));
        timeLog.setDeveloper(developer);
        timeLog.setJiraTicket(ticket);
        return timeLogRepository.save(timeLog);
    }

    @Override
    public TimeLog update(Long id, TimeLog timeLog) {
        var existing = findById(id);
        existing.setLoggedDate(timeLog.getLoggedDate());
        existing.setTimeSpentMinutes(timeLog.getTimeSpentMinutes());
        if (timeLog.getDeveloper() != null && timeLog.getDeveloper().getId() != null) {
            var developer = developerRepository.findById(timeLog.getDeveloper().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Developer", timeLog.getDeveloper().getId()));
            existing.setDeveloper(developer);
        }
        if (timeLog.getJiraTicket() != null && timeLog.getJiraTicket().getId() != null) {
            var ticket = ticketRepository.findById(timeLog.getJiraTicket().getId())
                    .orElseThrow(() -> new EntityNotFoundException("JiraTicket", timeLog.getJiraTicket().getId()));
            existing.setJiraTicket(ticket);
        }
        return timeLogRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        timeLogRepository.deleteById(id);
    }
}
