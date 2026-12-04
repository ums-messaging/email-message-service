package com.message.email.adaptor.out.persistence.jpa.entity;

import com.message.email.domain.group.SendJobGroup;
import io.hypersistence.utils.hibernate.id.Tsid;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "send_job_group", uniqueConstraints = {
        @UniqueConstraint(
                name="uq_group_event",
                columnNames = { "group_id" }
        )
    }
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class SendJobGroupEntity extends BaseEntity {
    @Id
    @Tsid
    private Long id;

    @Column(name = "group_id", nullable = false)
    private Long groupId;

    @Column(name = "group_key", nullable = false)
    private String groupKey;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "result_code")
    private String resultCode;

    @Column(name = "result_message")
    private String resultMessage;

    @Column(name = "total_count", nullable = false)
    private Integer totalCount;

    @Column(name = "success_count", nullable = false)
    private Integer successCount = 0;

    @Column(name = "fail_count", nullable = false)
    private Integer failCount = 0;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private EmailSendJobEntity sendJob;

    public static SendJobGroupEntity fromDomain(SendJobGroup domain) {
        SendJobGroupEntity entity = new SendJobGroupEntity(domain);
        return entity;
    }

    private SendJobGroupEntity(SendJobGroup jobGroup) {
        this.groupId = jobGroup.groupId();
        this.groupKey = jobGroup.groupKey();
        this.status = jobGroup.state().code();
        this.resultCode = jobGroup.resultCode();
        this.resultMessage = jobGroup.resultMessage();
        this.totalCount = jobGroup.totalCount();
        this.successCount = jobGroup.successCount();
        this.failCount = jobGroup.failCount();
    }
    public void assignSendJob(EmailSendJobEntity sendJob) {
        this.sendJob = sendJob;
    }
    public SendJobGroup toDomain() {
        return SendJobGroup.fromEntity(this);
    }
}