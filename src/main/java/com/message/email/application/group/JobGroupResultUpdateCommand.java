package com.message.email.application.group;

import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.group.JobGroupResult;
import com.message.email.domain.group.SendJobGroup;

public record JobGroupResultUpdateCommand(
        Long id,
        String status,
        String resultCode,
        String resultMessage
) {
    public static JobGroupResultUpdateCommand of(SendJobGroup jobGroup,
                                                 JobGroupStatus status,
                                                 JobGroupResult result) {
        String resultMessage = jobGroup.replaceResultMessage(result.resultMessage(), result.args());
        return new JobGroupResultUpdateCommand(
                jobGroup.id(),
                status.code(),
                result.resultCode(),
                resultMessage
        );
    }

    public static JobGroupResultUpdateCommand of(SendJobGroup jobGroup, String errorMessage) {
        return new JobGroupResultUpdateCommand(
                jobGroup.id(),
                jobGroup.state().code(),
                "ERROR",
                errorMessage
        );
    }
}
