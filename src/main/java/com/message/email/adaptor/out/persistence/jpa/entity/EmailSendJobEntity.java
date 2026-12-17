package com.message.email.adaptor.out.persistence.jpa.entity;

import com.github.f4b6a3.tsid.TsidCreator;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.job.Sender;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Persistable;

import java.time.LocalDateTime;


@Getter
@Entity
@Table(name = "email_send_job",
        uniqueConstraints = {
                @UniqueConstraint(
                        name="uq_send_request_key",
                        columnNames = {"id", "send_request_id"}
                ),
        }
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EmailSendJobEntity extends BaseEntity implements Persistable<Long> {
    @Id
    private Long id;

    private String customerId;
    private String customerKey;
    private String status;

    @Column(name = "sender")
    private String from;
    @Column(name = "sender_name")
    private String fromName;

    @Column(name = "send_request_id", nullable = false)
    private Long sendRequestId;

    @ManyToOne
    @JoinColumn(name = "message_id")
    private EmailSendMessageEntity message;

    private LocalDateTime sendStartedAt;
    private LocalDateTime sendEndedAt;

    public static EmailSendJobEntity fromDomain(EmailSendJob domain) {
        EmailSendJobEntity entity = new EmailSendJobEntity(domain);
        entity.assignFrom(domain.sender());
        return entity;
    }

    protected EmailSendJobEntity(EmailSendJob domain) {
        this.id = generateId(domain.id());
        this.sendRequestId = domain.sendRequestId();
        this.customerId = domain.customerId();
        this.customerKey = domain.customerKey();
        this.status = domain.state().name();
        this.createdAt = domain.createdAt();
        this.sendStartedAt = domain.sendStartedAt();
        this.sendEndedAt = domain.sendEndedAt();
    }



    private void assignFrom(Sender sender) {
        if(sender != null) {
            this.from = sender.from();
            this.fromName = sender.fromName();
        }
    }

    private Long generateId(Long id) {
        if(id == null) {
            return TsidCreator.getTsid().toLong();
        }
        return id;
    }


    public void assignSendMessage(EmailSendMessageEntity message) {
        this.message = message;
    }

    public EmailSendJob toDomain() {
        return EmailSendJob.fromEntity(this);
    }

    public void updateStatus(EmailSendJob sendJob) {
        this.status = sendJob.state().name();
        this.sendStartedAt = sendJob.sendStartedAt();
        this.sendEndedAt = sendJob.sendEndedAt();
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }

}
