package com.message.email.application.send.job.handler;

import com.message.email.application.send.job.model.MessageSendData;
import com.message.email.application.send.loader.EmailTemplateLoader;
import com.message.email.application.send.loader.model.TemplateLoadResult;
import com.message.email.application.send.mime.model.MimeMessage;
import com.message.email.domain.job.EmailSendJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.nio.file.Path;

@Slf4j
@Component
@RequiredArgsConstructor
public class SendMessageHandler {
    private final EmailTemplateLoader templateLoader;

    public MimeMessage executeHandler(Path templateDir, EmailSendJob sendJob, MessageSendData sendData)  {
        TemplateLoadResult template = templateLoader.load(templateDir, sendData);
        MimeMessage message = MimeMessage.of(sendJob.sender(), templateDir, sendData, template);
        return message;
    }
}
