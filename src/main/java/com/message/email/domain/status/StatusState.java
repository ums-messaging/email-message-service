package com.message.email.domain.status;


import com.message.email.application.common.mapper.EnumMapperType;

public interface StatusState {
    StatusState onEvent(StatusStateEvent event);
    EnumMapperType getCurrentCode();
}
