package com.message.email.domain.job;


import com.message.email.common.code.send.EmailSendStatusCode;

public interface EmailSendRequestState {
    EmailSendStatusCode currentStateCode();
}
