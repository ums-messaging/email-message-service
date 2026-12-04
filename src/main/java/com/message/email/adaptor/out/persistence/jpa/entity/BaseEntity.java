package com.message.email.adaptor.out.persistence.jpa.entity;

import com.github.f4b6a3.tsid.TsidCreator;
import com.github.f4b6a3.uuid.UuidCreator;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@MappedSuperclass
public abstract class BaseEntity {
    @Column(name = "created_at", nullable = false)
    protected LocalDateTime createdAt;
    @Column(name = "last_updated_at")
    protected LocalDateTime lastUpdatedAt;

    @Transient
    protected boolean isNew;
    protected void assignId(Long toId, Long fromId) {
        if(!Objects.isNull(toId)) {
            toId = fromId;
            return;
        }
        toId = TsidCreator.getTsid().toLong();
    }

    @PrePersist
    public void prePersist() {
        if(createdAt == null) {
            this.createdAt = LocalDateTime.now();
            this.isNew = true;
        }
    }
    @PostPersist
    public void postPersist() {
        this.lastUpdatedAt = LocalDateTime.now();
        this.isNew = false;
    }

    @PostLoad
    public void postLoad() {
        this.isNew = false;
    }
}
