package com.message.email.domain.target;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.message.email.domain.group.SendJobGroup;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Receiver(
        SendJobGroup group,
        Long id,
        String name,
        String email,
        Map<String, Object> messageVariable
) {
    public static Receiver of(SendJobGroup group, SendTargetPayload payload) {
        return new Receiver(
                group,
                null,
                payload.name(),
                payload.email(),
                payload.messageVariable()
        );
    }
}
