package com.scrumassistant.infrastructure.adapter.out.email;

import java.util.Map;

public interface EmailTemplateRenderer {

    String renderHtml(String templateName, Map<String, Object> context);

    String renderText(String templateName, Map<String, Object> context);
}
