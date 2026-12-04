package com.message.email.adaptor.in.config;

import com.message.email.adaptor.in.config.mapper.TemplateConfigMapper;
import com.message.email.adaptor.in.config.properties.TemplateProperties;
import com.message.email.application.template.config.TemplateConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TemplateConfigProvider {
    private final TemplateConfigMapper mapper;
    private final TemplateProperties properties;

    public TemplateConfig load() {
        return mapper.toConfig(properties);
    }
}
