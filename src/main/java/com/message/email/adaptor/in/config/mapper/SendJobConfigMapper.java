package com.message.email.adaptor.in.config.mapper;

import com.message.email.adaptor.in.config.properties.SendJobProperties;
import com.message.email.application.send.job.config.SendJobConfig;
import org.springframework.stereotype.Component;

@Component
public class SendJobConfigMapper {
    public SendJobConfig toConfig(SendJobProperties properties) {
        return SendJobConfig.from(properties);
    }
}
