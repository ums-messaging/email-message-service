package com.message.email.domain.exception.code;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SendJobGroupErrorCode implements DomainErrorCode {
    ALREADY_SEND_COMPLETED("이미 발송이 완료된 그룹은 {0}상태로 변경이 불가능합니다."),
    NOT_AVAILABLE_CHANGE_STATE("{0}상태에서 {1} 상태로 변경이 불가합니다."),
    ALREADY_SEND_ERROR("이미 발송이 실패된 그룹입니다.")
    ;
    private final String errorMessage;
}
