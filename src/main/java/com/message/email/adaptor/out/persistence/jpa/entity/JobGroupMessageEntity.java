package com.message.email.adaptor.out.persistence.jpa.entity;

import com.github.f4b6a3.tsid.TsidCreator;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Persistable;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "job_group_message")
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class JobGroupMessageEntity implements Persistable<Long> {
    @Id
    private Long id;
    private String message;
    @ManyToOne
    @JoinColumn(name = "group_id")
    private SendJobGroupEntity jobGroup;

    @Transient
    private boolean isNew;
    private LocalDateTime createdAt;

    public static JobGroupMessageEntity of(SendJobGroupEntity group, String message) {
        return new JobGroupMessageEntity(group, message);
    }

    private JobGroupMessageEntity(SendJobGroupEntity jobGroup, String message) {
        this.jobGroup = jobGroup;
        this.message = message;
    }

    public void assignSendJobGroup(SendJobGroupEntity jobGroup) {
        this.jobGroup = jobGroup;
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }

    @PrePersist
    public void prePersist() {
        if(this.id == null) {
            this.id = TsidCreator.getTsid().toLong();
            this.createdAt = LocalDateTime.now();
            this.isNew = true;
            return;
        }
        this.isNew = false;
    }

    @PostLoad
    public void postLoad() {
        this.isNew = false;
    }
}
