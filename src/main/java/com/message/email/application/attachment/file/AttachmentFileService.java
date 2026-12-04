package com.message.email.application.attachment.file;

import com.message.email.adaptor.out.storage.AwsS3FileMetadataResponse;
import com.message.email.adaptor.out.storage.AwsS3Repository;
import com.message.email.application.common.mapper.EnumMapperFactory;
import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.common.code.message.AttachmentType;
import com.message.email.common.code.message.MessageCode;
import com.message.email.common.code.send.EmailSendCode;
import com.message.email.application.attachment.model.AttachmentFindResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AttachmentFileService {
    private final EnumMapperFactory factory;
    private final AwsS3Repository fileRepository;

    public AttachmentFindResult getAttachmentResult(String type, String fileKey) {
        EnumMapperValue typeValue = factory.findEnumMapperValue(MessageCode.ATTACHMENT_TYPE, type);
        if(AttachmentType.DIRECT.code().equals(typeValue.code())) {
            AwsS3FileMetadataResponse response = fileRepository.getFileMetadata(fileKey);
            return AttachmentFindResult.of(typeValue, response);
        }
        return AttachmentFindResult.of(typeValue, fileKey); // 예외처리하기
    }
}
