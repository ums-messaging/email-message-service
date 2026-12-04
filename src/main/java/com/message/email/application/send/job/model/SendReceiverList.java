package com.message.email.application.send.job.model;

import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.target.Receiver;

import java.util.List;

public record SendReceiverList(
        SendJobGroup jobGroup,
        List<Receiver> receivers

) {
    public static SendReceiverList of(SendJobGroup group, List<Receiver> receivers) {
        return new SendReceiverList(
            group, receivers
        );
    }
}
