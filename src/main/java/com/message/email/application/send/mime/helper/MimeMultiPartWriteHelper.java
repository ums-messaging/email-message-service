package com.message.email.application.send.mime.helper;

import com.message.email.adaptor.out.storage.AwsS3Repository;
import com.message.email.application.message.handler.EmailConvertHandler;
import com.message.email.application.message.generator.policy.model.AttachMessage;
import com.message.email.application.send.mime.model.MimeMessage;
import com.message.email.application.send.mime.writer.MimeWriter;
import com.message.email.application.send.mime.model.MimeAttachFile;
import com.message.email.domain.target.Receiver;
import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Component(value = "mimeAttachmentWriter")
public class MimeMultiPartWriteHelper extends MimeMessageWriteHelper {
    private final AwsS3Repository repository;
    private final List<EmailConvertHandler> handlers;

    public MimeMultiPartWriteHelper(@Qualifier("mimeImageWriter") MimeWriteHelper writer,
                                    AwsS3Repository repository,
                                    List<EmailConvertHandler> handlers) {
        super(writer);
        this.repository = repository;
        this.handlers = handlers;
    }

    @Override
    public Writer write(MimeWriter writer, Receiver receiver) throws IOException, TemplateException {
        MimeMessage mimeMessage = writer.mimeMessage();
        if(mimeMessage.attachments().size() > 0) {
            mimeMessage.setMultipartHeader(writer);
            super.write(writer, receiver);

            for(MimeAttachFile multiPart : mimeMessage.attachments()) {
                AttachMessage message = multiPart.message();
                Path path = getFilePath(receiver, multiPart, message);
                try (InputStream is = getInputStream(message, path)) {
                    multiPart.setMultipartHeader(writer, receiver.messageVariable());
                    multiPart.setAttachmentAndDownloadName(writer, receiver.messageVariable());
                    writer.write(is);
                }
            }
            mimeMessage.setMultipartFooter(writer);
            return writer.writer();
        } else {
            return super.write(writer, receiver);
        }
    }

    private InputStream getInputStream(AttachMessage message, Path path) {
        return Optional.ofNullable(path)
                .map(f -> {
                    try {
                        return Files.newInputStream(f);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                })
                .orElseGet(() -> repository.getFileContent(message.fileKey()));
    }

    private Path getFilePath(Receiver receiver, MimeAttachFile multiPart, AttachMessage message) {
        return handlers.stream()
                .filter(h -> h.supports(message.convertType(), message.encryptionType()))
                .findFirst()
                .map(h -> {
                    try {
                        return h.handle(multiPart, receiver.messageVariable());
                    } catch (Exception e) {
                        e.printStackTrace();
                        return null;
                    }
                })
                .orElseGet(() -> multiPart.file());
    }
}
