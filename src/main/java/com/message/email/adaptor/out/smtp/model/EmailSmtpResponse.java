package com.message.email.adaptor.out.smtp.model;

import com.message.email.common.code.send.SendResultCode;
import com.message.email.common.code.send.SmtpCommandType;

public record EmailSmtpResponse(
        SmtpCommandType commandType,
        SendResultCode result,
        int resultCode,
        String resultMessage
) {

//    public static EmailSmtpResponse of(String message) {
//        String resultCode;
//        String resultMessage;
//        try {
//            resultCode = message.substring(0, 3);
//            resultMessage = message.substring(4, message.length()-1) ;
//            int code = Integer.parseInt(resultCode);
//            return new EmailSmtpResponse(EmailResultCode.FAIL, code, resultMessage);
//        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
//            return new EmailSmtpResponse(EmailResultCode.RETRY, 701, message);
//        }
//    }

    public static EmailSmtpResponse of(SmtpCommandType commandType, SendResultCode result, int code, String message) {
        return new EmailSmtpResponse(commandType,result, code, message);
    }
    public static EmailSmtpResponse of(SmtpCommandType commandType) {
        return new EmailSmtpResponse(commandType, SendResultCode.SUCCESS, 250, null);
    }
}
