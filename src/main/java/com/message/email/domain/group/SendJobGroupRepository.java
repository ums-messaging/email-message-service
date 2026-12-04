package com.message.email.domain.group;

import com.message.email.application.group.JobGroupResultUpdateCommand;
import com.message.email.common.code.group.JobGroupStatus;

public interface SendJobGroupRepository {
    SendJobGroup save(Long jobId, SendJobGroup jobGroup);
    SendJobGroup updateResult(JobGroupResultUpdateCommand command);
    int updateStateAndResult(Long jobId, JobGroupStatus status, String resultMessage);
}
