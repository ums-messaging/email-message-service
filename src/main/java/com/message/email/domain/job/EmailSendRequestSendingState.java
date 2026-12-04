package com.message.email.domain.job;


import com.message.email.common.code.send.EmailSendStatusCode;

public class EmailSendRequestSendingState implements EmailSendRequestState {

    @Override
    public EmailSendStatusCode currentStateCode() {
        return EmailSendStatusCode.SENDING;
    }
}
