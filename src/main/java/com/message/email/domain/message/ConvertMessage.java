package com.message.email.domain.message;

import com.message.email.adaptor.in.rest.message.request.MessageCreateRequest;
import com.message.email.common.code.message.ConvertType;
import com.message.email.common.code.message.EmailType;
import com.message.email.domain.common.MultiPartFile;

public record ConvertMessage (
        ConvertType convertType,
        MultiPartFile metadata
) {

    public static ConvertMessage of(EmailType emailType, ConvertType convertType, MessageCreateRequest request) {
        ConvertType resolvedConvertType = convertType;
        if(emailType == EmailType.SECURITY && convertType == ConvertType.NONE) {
            resolvedConvertType = ConvertType.HTML;
        }
        MultiPartFile metadata = new MultiPartFile(request.fileKeyTemplate(), request.attachmentName(), request.downloadName());
        ConvertMessage convertMessage = new ConvertMessage(convertType, metadata);
        if(convertMessage.convertType != ConvertType.NONE) {
            metadata.validateAttachmentName();
            metadata.validateDownloadName();
            metadata.validateFileKeyTemplate();
        }
        return convertMessage;
    }
}
