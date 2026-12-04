package com.message.email.domain.status;


import com.message.email.application.common.mapper.EnumMapperType;

public interface StatusStateType extends EnumMapperType {
    StatusState createStatus();
}
