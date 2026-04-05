package com.scrumassistant.domain.port.in;

import com.scrumassistant.domain.model.TimeLog;

import java.util.List;

public interface TimeLogUseCase {
    List<TimeLog> findAll();
    TimeLog findById(Long id);
    TimeLog create(TimeLog timeLog);
    TimeLog update(Long id, TimeLog timeLog);
    void delete(Long id);
}
