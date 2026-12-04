package com.message.email.application.send.receiver;

import com.message.email.common.util.JsonUtil;
import com.message.email.domain.group.JobGroupMessageRepository;
import com.message.email.domain.group.SendJobGroup;
import com.message.email.domain.target.Receiver;
import com.message.email.domain.target.SendTargetPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobGroupMessageCreateService {
    private final JobGroupMessageRepository repository;


    @Transactional
    public List<Receiver> createGroupItems(SendJobGroup jobGroup, List<SendTargetPayload> payloads) {
        List<Receiver> receivers = toGroupItems(jobGroup, payloads);
        String json = JsonUtil.toJson(receivers);
        String saved = repository.save(jobGroup.id(), json);
        return JsonUtil.toList(saved, Receiver.class);
    }

    private List<Receiver> toGroupItems(SendJobGroup jobGroup, List<SendTargetPayload> payloads) {
        return payloads.stream()
                .map(payload -> Receiver.of(jobGroup, payload))
                .toList();
    }
}
