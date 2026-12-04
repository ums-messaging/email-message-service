package com.message.email.adaptor.in.config.properties;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope
@ConfigurationProperties(prefix = "email.result")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SendResultProperties {
    private String successTopic;
    private String failTopic;
    private String retryTopic;
}
