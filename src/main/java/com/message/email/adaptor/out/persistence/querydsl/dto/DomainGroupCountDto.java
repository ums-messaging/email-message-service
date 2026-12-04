package com.message.email.adaptor.out.persistence.querydsl.dto;

public record DomainGroupCountDto(
        String domainKey,
        long totalCount
) {
}
