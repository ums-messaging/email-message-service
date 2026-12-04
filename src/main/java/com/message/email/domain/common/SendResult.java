package com.message.email.domain.common;


import com.message.email.common.code.send.SendResultCode;

public record SendResult(
        SendResultCode resultCode,
        String resultMessage
) {
    public static SendResult of( String message) {

        return new SendResult(
                SendResultCode.FAIL, message
        );
    }
    public static SendResult of(String resultCode, String resultMessage) {
        return new SendResult(
                SendResultCode.valueOf(resultCode),
                resultMessage
        );
    }

    public static SendResult of() {
        return new SendResult(SendResultCode.SUCCESS, null);
    }
}
