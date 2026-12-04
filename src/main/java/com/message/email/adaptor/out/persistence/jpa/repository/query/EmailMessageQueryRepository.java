package com.message.email.adaptor.out.persistence.jpa.repository.query;


import com.message.email.application.message.query.result.SendMessageQueryResult;

import java.util.Optional;
import java.util.UUID;

public interface EmailMessageQueryRepository {
    Optional<SendMessageQueryResult> findWithTemplateById(Long messageId);
}
