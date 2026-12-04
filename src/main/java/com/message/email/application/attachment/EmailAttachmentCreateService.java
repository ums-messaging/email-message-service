package com.message.email.application.attachment;


import com.message.email.adaptor.in.rest.message.request.AttachmentRequest;
import com.message.email.application.attachment.file.AttachmentFileService;
import com.message.email.application.attachment.model.AttachmentFindResult;
import com.message.email.application.attachment.model.AttachmentCreateCommand;
import com.message.email.domain.attachment.EmailAttachment;
import com.message.email.domain.attachment.EmailAttachmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailAttachmentCreateService {
    private final AttachmentFileService fileService;
    private final EmailAttachmentRepository repository;

    @Transactional
    public List<EmailAttachment> create(Long messageId, List<AttachmentRequest> requests) {
        List<EmailAttachment> attachments = requests.stream()
                .map(request -> {
                    AttachmentFindResult result = fileService.getAttachmentResult(request.type(), request.fileKey());
                    return AttachmentCreateCommand.of(request, result);
                })
                .map(EmailAttachment::of)
                .toList();
        return repository.saveAll(messageId, attachments);
    }
}
