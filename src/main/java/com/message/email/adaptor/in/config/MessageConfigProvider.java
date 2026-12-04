package com.message.email.adaptor.in.config;

import com.message.email.adaptor.in.config.mapper.MessageConfigMapper;
import com.message.email.adaptor.in.config.properties.MessageProperties;
import com.message.email.application.message.config.SecurityMailConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageConfigProvider {
    private final MessageConfigMapper mapper;
    private final MessageProperties properties;

    public SecurityMailConfig loadSecurityMail() {
        return mapper.toSecurityConfig(properties);
    }
}
