package com.message.email.application.send.event;

import com.message.email.adaptor.in.config.properties.SendResultProperties;

public record SendResultConfig(
        String successTopic,
        String failTopic,
        String retryTopic
) {
    public static SendResultConfig of(SendResultProperties properties) {
        return new SendResultConfig(
                properties.getSuccessTopic(),
                properties.getFailTopic(),
                properties.getRetryTopic()
        );
    }
}
