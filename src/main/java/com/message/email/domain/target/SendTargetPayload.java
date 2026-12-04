package com.message.email.domain.target;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.*;

public record SendTargetPayload (
        Long id,
        Long groupId,
        String groupKey,
        String targetKey,
        String name,
        @JsonAlias("contact")
        String email,
        Map<String, Object> messageVariable
) {
}
