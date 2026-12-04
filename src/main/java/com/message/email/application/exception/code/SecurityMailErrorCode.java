package com.message.email.application.exception.code;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum SecurityMailErrorCode implements BusinessErrorCode {
    CREATE_FAIL("보안메일 생성에 실패했습니다.");
    private final String errorMessage;
    @Override
    public String errorMessage() {
        return this.errorMessage;
    }
}
