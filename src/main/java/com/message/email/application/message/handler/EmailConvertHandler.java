package com.message.email.application.message.handler;

import com.message.email.common.code.message.ConvertType;
import com.message.email.common.code.security.EncryptionTypeEnum;
import com.message.email.application.send.mime.model.MimeAttachFile;

import java.nio.file.Path;
import java.util.Map;

public interface EmailConvertHandler {
    boolean supports(ConvertType convertType, EncryptionTypeEnum encryptionType);
    Path handle(MimeAttachFile attachFile, Map<String, Object> dataParam) throws Exception;
}


