package com.message.email.domain.target.state;

import com.message.email.common.code.target.SendTargetRequestStatusCode;
import com.message.email.domain.status.StatusState;

public interface SendTargetRequestState extends StatusState {
    SendTargetRequestStatusCode currentStateCode();
}
