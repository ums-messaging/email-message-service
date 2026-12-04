package com.message.email.common.code.send;

import com.message.email.domain.status.StatusState;
import com.message.email.domain.status.StatusStateType;

public enum EmailSendStatusCode implements StatusStateType {
    CREATE, SENDING, FAILED, COMPLETED;

    @Override
    public String code() {
        return null;
    }

    @Override
    public String value() {
        return null;
    }

    @Override
    public String description() {
        return null;
    }

    @Override
    public StatusState createStatus() {
        return null;
    }
}
