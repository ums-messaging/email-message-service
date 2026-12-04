package com.message.email.domain.group.state;


import com.message.email.common.code.group.JobGroupStatus;
import com.message.email.domain.status.StatusState;

public interface JobGroupState extends StatusState {
    @Override
    JobGroupStatus getCurrentCode();
    JobGroupStatusContext changeState(JobGroupState state);
}

