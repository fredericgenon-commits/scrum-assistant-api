package com.scrumassistant.infrastructure.adapter.out.email;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.templatemode.TemplateMode;

import jakarta.annotation.PostConstruct;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ThymeleafEmailTemplateRenderer implements EmailTemplateRenderer {

    private final TemplateEngine htmlEngine = new TemplateEngine();
    private final TemplateEngine textEngine = new TemplateEngine();

    @PostConstruct
    void init() {
        htmlEngine.setTemplateResolver(buildResolver(TemplateMode.HTML, ".html"));
        textEngine.setTemplateResolver(buildResolver(TemplateMode.TEXT, ".txt"));
    }

    private ClassLoaderTemplateResolver buildResolver(TemplateMode mode, String suffix) {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(suffix);
        resolver.setTemplateMode(mode);
        resolver.setCharacterEncoding("UTF-8");
        resolver.setCacheable(true);
        return resolver;
    }

    @Override
    public String renderHtml(String templateName, Map<String, Object> context) {
        return htmlEngine.process(templateName, new Context(java.util.Locale.ENGLISH, context));
    }

    @Override
    public String renderText(String templateName, Map<String, Object> context) {
        return textEngine.process(templateName, new Context(java.util.Locale.ENGLISH, context));
    }
}
