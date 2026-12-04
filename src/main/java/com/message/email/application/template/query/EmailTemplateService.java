package com.message.email.application.template.query;

import com.message.email.domain.template.EmailTemplate;
import com.message.email.domain.template.EmailTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmailTemplateService {
    private final EmailTemplateRepository repository;

    public EmailTemplate findTemplate(Long id) {
        return repository.findById(id).orElseThrow();
    }
}
