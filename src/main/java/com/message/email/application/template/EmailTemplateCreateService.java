package com.message.email.application.template;

import com.message.email.adaptor.in.rest.template.request.EmailTemplateCreateRequest;
import com.message.email.application.template.command.EmailTemplateCreateCommand;
import com.message.email.application.template.query.TemplateFileService;
import com.message.email.application.template.query.model.EmailTemplateFileResult;
import com.message.email.domain.template.EmailTemplate;
import com.message.email.domain.template.EmailTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmailTemplateCreateService {
    private final TemplateFileService queryService;
    private final EmailTemplateRepository repository;

    @Transactional
    public EmailTemplate create(String customerId, EmailTemplateCreateRequest request) {
        EmailTemplateFileResult result = queryService.findTemplate(customerId, request.templateKey());
        EmailTemplateCreateCommand command = EmailTemplateCreateCommand.of(customerId, request, result.templateContentMap(), result.imageDir());
        EmailTemplate template = EmailTemplate.of(command);
        return repository.save(template);
    }
}
