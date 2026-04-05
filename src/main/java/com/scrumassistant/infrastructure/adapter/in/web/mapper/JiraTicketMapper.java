package com.scrumassistant.infrastructure.adapter.in.web.mapper;

import com.scrumassistant.domain.model.DeliveryMethod;
import com.scrumassistant.domain.model.JiraTicket;
import com.scrumassistant.infrastructure.adapter.in.web.dto.CreateJiraTicketRequest;
import com.scrumassistant.infrastructure.adapter.in.web.dto.JiraTicketDto;

import java.util.Collections;

public final class JiraTicketMapper {

    private JiraTicketMapper() {}

    public static JiraTicketDto toDto(JiraTicket ticket) {
        return new JiraTicketDto(
                ticket.getId(),
                ticket.getKey(),
                ticket.getSummary(),
                ticket.getRequirement(),
                ticket.getDeliveryMethod() != null ? ticket.getDeliveryMethod().name() : null,
                ticket.getProject(),
                ticket.getTimeLogs() != null
                        ? ticket.getTimeLogs().stream().map(TimeLogMapper::toDto).toList()
                        : Collections.emptyList()
        );
    }

    public static JiraTicket toEntity(CreateJiraTicketRequest request) {
        return JiraTicket.builder()
                .key(request.key())
                .summary(request.summary())
                .requirement(request.requirement())
                .deliveryMethod(request.deliveryMethod() != null
                        ? DeliveryMethod.valueOf(request.deliveryMethod())
                        : null)
                .project(request.project())
                .build();
    }
}
