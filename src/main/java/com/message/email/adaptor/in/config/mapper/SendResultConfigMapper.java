package com.message.email.adaptor.in.config.mapper;

import com.message.email.adaptor.in.config.properties.SendResultProperties;
import com.message.email.application.send.event.SendResultConfig;
import org.springframework.stereotype.Component;

@Component
public class SendResultConfigMapper {
    public SendResultConfig toConfig(SendResultProperties properties) {
        return SendResultConfig.of(properties);
    }
}
