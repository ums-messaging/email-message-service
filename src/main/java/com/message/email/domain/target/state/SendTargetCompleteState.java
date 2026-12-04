package com.message.email.domain.target.state;


import com.message.email.common.code.target.SendTargetRequestStatusCode;
import com.message.email.application.common.mapper.EnumMapperType;
import com.message.email.domain.status.StatusState;
import com.message.email.domain.status.StatusStateEvent;

public class SendTargetCompleteState implements SendTargetRequestState {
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
        return SendTargetRequestStatusCode.COMPLETED;
    }
}
