package com.message.email.domain.target;

import java.util.List;

public interface SendTargetResultRepository {
    SendTargetResult save(SendTargetResult result);
    List<SendTargetResult> findByJobId(Long jobId);
}
