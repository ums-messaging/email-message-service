package com.message.email.application.send.event;

import com.message.email.adaptor.in.config.SendResultConfigProvider;
import com.message.email.adaptor.in.queue.kafka.payload.SendResultPayload;
import com.message.email.common.code.event.SendOutboxEventType;
import com.message.email.common.code.group.JobGroupEventType;
import com.message.email.common.code.send.SendResultCode;
import com.message.email.common.util.JsonUtil;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.job.EmailSendJob;
import com.message.email.domain.outbox.SendOutboxEvent;
import com.message.email.domain.target.SendTargetResult;
import com.message.email.domain.target.SendTargetResultRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class JobGroupCompleteEventPayloadAssembler implements JobGroupEventPayloadAssembler {
    private final SendTargetResultRepository repository;
    private final SendResultConfigProvider provider;

    @Override
    public boolean supports(JobGroupEventType eventType) {
        return eventType == JobGroupEventType.SEND_COMPLETED;
    }

    @Override
    public List<SendOutboxEvent> createOutboxEvent(EmailSendJob job, SendJobGroup group) {
        List<SendTargetResult> sendResultList = repository.findByJobId(job.id());

        List<SendResultPayload> payloads = sendResultList.stream()
                .map(result -> SendResultPayload.of(job.sendRequestId(), group, result))
                .toList();

        Map<SendResultCode, List<SendResultPayload>> resultList =
                                                        groupingBySendResult(payloads);

        return resultList.entrySet()
                .stream()
                .map(entry -> {
                    String topic = provider.getTopic(entry.getKey());
                    String json = JsonUtil.toJson(entry.getValue());
                    return group.createSendEventBox(
                            SendOutboxEventType.GROUP_SEND_COMPLETED,
                            topic,
                            json
                    );
                }).toList();
    }

    private Map<SendResultCode, List<SendResultPayload>> groupingBySendResult(List<SendResultPayload> payloads) {
        return payloads.stream()
                .collect(Collectors.groupingBy(v -> {
                    String resultCode = v.resultCode();
                    if (resultCode.startsWith("2")) {
                        return SendResultCode.SUCCESS;
                    } else if (resultCode.startsWith("7") || resultCode.startsWith("4")) {
                        return SendResultCode.RETRY;
                    } else {
                        return SendResultCode.FAIL;
                    }
                }));
    }


}
