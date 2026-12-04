package com.message.email.application.result;

import com.message.email.domain.target.SendTargetResult;
import com.message.email.domain.target.SendTargetResultRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendTargetResultUploadService {
    private final SendTargetResultRepository repository;

    @Transactional
    public SendTargetResult upload(SendTargetResult result) {
        SendTargetResult saved = repository.save(result);
        return result;
    }
}
