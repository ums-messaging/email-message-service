package com.message.email.application.send.event;

import com.message.email.domain.target.SendTargetResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobGroupEventPublishService {
    private final JobGroupEventFactory factory;
    private final SendTargetResultRepository repository;

    @Transactional
    public void createJobGroupEvent() {

    }
}
