package com.message.email.adaptor.out.persistence.jpa.entity;

import com.github.f4b6a3.tsid.TsidCreator;
import com.message.email.domain.target.SendTargetResult;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Optional;

@Entity
@Table(name = "send_target_result",
        uniqueConstraints = {
            @UniqueConstraint(
                name="uq_target_key",
                columnNames = {"send_request_id", "email"}
            )
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SendTargetResultEntity extends BaseEntity {
    @Id
    private Long id;
    private String sendStep;
    private String resultCode;

    @Column(name = "result_message", length = 2000)
    private String resultMessage;
    private LocalDateTime sentAt;

    @Column(name = "email", nullable = false)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private EmailSendJobEntity sendJob;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private SendJobGroupEntity group;

    public static SendTargetResultEntity fromDomain(SendTargetResult domain) {
        SendTargetResultEntity entity = new SendTargetResultEntity(domain);
        return entity;
    }

    private SendTargetResultEntity(SendTargetResult domain) {
        this.id = Optional.ofNullable(domain.getId()).orElseGet(() -> TsidCreator.getTsid().toLong());
        this.sendStep = domain.getSendStep();
        this.resultCode = domain.getResultCode();
        this.resultMessage = domain.getResultMessage();
        this.email = domain.getEmail();
        this.sentAt = domain.getSentAt();
    }
    public SendTargetResult toDomain() {
        return SendTargetResult.fromEntity(this);
    }
}
