package com.message.email.domain.target;

import com.message.email.common.code.target.SendTargetErrorTypeCode;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SendTargetError {
    private Long id;
    private Long targetId;
    private Long sendRequestId;
    private SendTargetErrorTypeCode errorType;
    private String errorMessage;
    private Long groupId;
    private String payload;
    private LocalDateTime createdAt;

}
