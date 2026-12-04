package com.message.email.application.exception.code;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum EmailSendRequestErrorCode implements BusinessErrorCode {
    NOT_AVAILABLE_SEND_REQUEST("현재 발송 상태는 {0} 입니다.");

    private final String errorMessage;

    @Override
    public String errorMessage() {
        return errorMessage;
    }
}
