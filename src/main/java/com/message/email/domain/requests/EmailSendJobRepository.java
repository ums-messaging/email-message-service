package com.message.email.domain.requests;
import com.message.email.application.requests.result.SendRequestQueryResult;
import com.message.email.domain.job.EmailSendJob;

import java.util.Optional;

public interface EmailSendJobRepository {
    EmailSendJob save(EmailSendJob sendRequest);
    Optional<EmailSendJob> findById(Long id);
    Optional<SendRequestQueryResult> findByIdForSendRequest(Long id);
    void updateStatus(EmailSendJob sendRequest);

}
