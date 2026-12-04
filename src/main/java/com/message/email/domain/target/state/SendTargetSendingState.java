package com.message.email.domain.target.state;

import com.message.email.application.common.mapper.EnumMapperType;
import com.message.email.domain.status.StatusState;
import com.message.email.domain.status.StatusStateEvent;
import com.message.email.common.code.target.SendTargetRequestStatusCode;

public class SendTargetSendingState implements SendTargetRequestState {
    @Override
    public StatusState onEvent(StatusStateEvent event) {
        return null;
    }

    @Override
    public EnumMapperType getCurrentCode() {
        return null;
    }

    @Override
    public SendTargetRequestStatusCode currentStateCode() {
        return SendTargetRequestStatusCode.SENDING;
    }
}
