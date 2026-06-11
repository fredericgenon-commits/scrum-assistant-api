package com.scrumassistant.domain.port.out;

import java.util.List;

public interface EmailSenderPort {

    void send(EmailMessage message);

    record EmailMessage(
            String from,
            List<String> to,
            String subject,
            String htmlBody,
            String textBody
    ) {}
}
