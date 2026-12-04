package com.message.email.application.exception.code;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum EmailSendMessageErrorCode implements BusinessErrorCode {
    CONVERT_ERROR("변환 중 오류 발생");
    private final String errorMessage;
    @Override
    public String errorMessage() {
        return this.errorMessage;
    }
}
