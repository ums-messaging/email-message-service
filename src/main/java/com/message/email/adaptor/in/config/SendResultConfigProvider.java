package com.message.email.adaptor.in.config;

import com.message.email.adaptor.in.config.mapper.SendResultConfigMapper;
import com.message.email.adaptor.in.config.properties.SendResultProperties;
import com.message.email.common.code.send.SendResultCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SendResultConfigProvider {
    private final SendResultProperties properties;
    private final SendResultConfigMapper mapper;

    public String getTopic(SendResultCode resultCode) {
        switch (resultCode) {
            case SUCCESS -> {
                return properties.getSuccessTopic();
            }
            case FAIL -> {
                return properties.getFailTopic();
            }
            case RETRY -> {
                return properties.getRetryTopic();
            }
        }
        return properties.getFailTopic();
    }

}
