package com.message.email.common.code.group;

import com.message.email.domain.group.state.JobGroupRequestState;
import com.message.email.domain.group.state.JobGroupState;
import com.message.email.domain.status.StatusStateType;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum JobGroupStatus implements StatusStateType {
    REQUEST("R", "발송요청") {
        @Override
        public JobGroupState createStatus() {
            return new JobGroupRequestState();
        }
    },
    SENDING("S", "발송중") {
        @Override
        public JobGroupState createStatus() {
            return new JobGroupRequestState();
        }
    },
    ERROR("O", "발송실패") {
        @Override
        public JobGroupState createStatus() {
            return new JobGroupRequestState();
        }
    },
    COMPLETE("E", "발송완료") {
        @Override
        public JobGroupState createStatus() {
            return new JobGroupRequestState();
        }
    };

    private final String value;
    private final String description;

    @Override
    public String code() {
        return this.name();
    }

    @Override
    public String value() {
        return this.value;
    }

    @Override
    public String description() {
        return this.description;
    }

    @Override
    public JobGroupState createStatus() {
        return this.createStatus();
    }
}
