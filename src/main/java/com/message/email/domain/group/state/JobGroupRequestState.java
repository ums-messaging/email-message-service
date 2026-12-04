package com.message.email.domain.group.state;

import com.message.email.application.common.mapper.EnumMapperType;
import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.exception.SendJobGroupDomainException;
import com.message.email.domain.exception.code.SendJobGroupErrorCode;
import com.message.email.domain.status.StatusState;
import com.message.email.domain.status.StatusStateEvent;

public class JobGroupRequestState implements JobGroupState {
    @Override
    public StatusState onEvent(StatusStateEvent event) {
        return null;
    }

    @Override
    public JobGroupStatus getCurrentCode() {
        return JobGroupStatus.REQUEST;
    }

    @Override
    public JobGroupStatusContext changeState(JobGroupState state) {
        switch (state.getCurrentCode()) {
            case COMPLETE -> {
                new JobGroupCompleteState();
            }
        }
        throw SendJobGroupDomainException.of(SendJobGroupErrorCode.NOT_AVAILABLE_CHANGE_STATE,
                this.getCurrentCode().description(),
                state.getCurrentCode().description());
    }
}
