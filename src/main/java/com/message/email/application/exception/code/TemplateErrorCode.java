package com.message.email.application.exception.code;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum TemplateErrorCode implements BusinessErrorCode {
    TEMPLATE_PARSE_FAIL("템플릿 메시지 치환에 실패했습니다. 에러메시지 = {0}"),
    TEMPLATE_LOAD_FAIL("템플릿 로드에 실패했습니다. 에러메시지 = {0}")
    ;
    private final String errorMessage;

    @Override
    public String errorMessage() {
        return this.errorMessage;
    }
}
