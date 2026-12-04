package com.message.email.domain.group.state;

import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.exception.SendJobGroupDomainException;
import com.message.email.domain.exception.code.SendJobGroupErrorCode;
import com.message.email.domain.status.StatusState;
import com.message.email.domain.status.StatusStateEvent;

public class JobGroupCompleteState implements JobGroupState {
    @Override
    public StatusState onEvent(StatusStateEvent event) {
        return null;
    }

    @Override
    public JobGroupStatus getCurrentCode() {
        return JobGroupStatus.COMPLETE;
    }

    @Override
    public JobGroupStatusContext changeState(JobGroupState state) {
        throw SendJobGroupDomainException.of(
                SendJobGroupErrorCode.ALREADY_SEND_COMPLETED, state.getCurrentCode().description()
        );
    }
}
