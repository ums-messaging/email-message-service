package com.message.email.application.send.command;

import com.message.email.domain.target.state.SendTargetRequestState;

public record SendTargetResultUpdateCommand(
        Long targetId,
        Long sendBatchId,
        SendTargetRequestState state,
        String resultCode,
        String resultMessage
) {

}
