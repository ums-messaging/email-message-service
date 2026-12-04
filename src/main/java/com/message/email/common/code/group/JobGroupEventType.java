package com.message.email.common.code.group;

import com.message.email.domain.status.StatusStateEvent;
import com.message.email.domain.status.StatusStateType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum JobGroupEventType implements StatusStateEvent {
    SEND_COMPLETED {
        @Override
        public JobGroupStatus stateType() {
            return JobGroupStatus.COMPLETE;
        }
    };

    @Override
    public StatusStateType stateType() {
        return this.stateType();
    }

}
