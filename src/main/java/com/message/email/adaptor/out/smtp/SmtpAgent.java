package com.message.email.adaptor.out.smtp;


import com.message.email.adaptor.out.smtp.model.EmailSmtpResponse;
import com.message.email.adaptor.out.smtp.model.SmtpSessionInfo;
import com.message.email.adaptor.out.storage.AwsS3Repository;
import com.message.email.application.exception.BusinessException;
import com.message.email.application.exception.EmailTemplateException;
import com.message.email.application.exception.code.TemplateErrorCode;
import com.message.email.application.result.SendTargetResultUploadService;
import com.message.email.application.send.mime.helper.MimeWriteHelper;
import com.message.email.application.send.mime.model.MimeMessage;
import com.message.email.application.send.mime.writer.MimeWriter;
import com.message.email.common.code.send.SendResultCode;
import com.message.email.common.code.send.SmtpCommandType;
import com.message.email.common.util.FileUtil;
import com.message.email.domain.target.*;
import freemarker.template.TemplateException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
@Slf4j
@Component
public class SmtpAgent {
    private final AwsS3Repository fileRepository;
    private final MimeWriteHelper helper;
    private final SendTargetResultUploadService uploadService;

    public SmtpAgent(SendTargetResultUploadService uploadService,
                     AwsS3Repository fileRepository,
                     @Qualifier("mimeAttachmentWriter")  MimeWriteHelper helper) {
        this.fileRepository = fileRepository;
        this.helper = helper;
        this.uploadService = uploadService;
    }

    @Transactional
    public SendTargetResult send(SmtpSessionInfo session,
                                  MimeMessage mimeMessage,
                                  Receiver receiver) {
        SmtpCommandType commandType = SmtpCommandType.CONNECT;
        EmailSmtpResponse response = null;
        Path tempFile = null;
        tempFile = FileUtil.createTempFile(String.valueOf(receiver.id()), ".eml");
        try (BufferedWriter w = Files.newBufferedWriter(
                    tempFile,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.TRUNCATE_EXISTING)) {

            MimeWriter writer = MimeWriter.of(session, w, mimeMessage);
            commandType = writer.setHeaders(receiver.email(), receiver.messageVariable());
            commandType = writer.setMailFrom();
            commandType = writer.setReceiver(receiver.email());
            commandType = writer.setData();
            helper.write(writer, receiver);
            commandType = writer.setFinish();
            fileRepository.upload(tempFile.toFile(),
                    "email/mime/%s/%s/%s.eml".formatted(
                            receiver.group().groupKey(),
                            receiver.group().groupId(), receiver.id()));
            response = EmailSmtpResponse.of(commandType);
        } catch (TemplateException e) {
            throw EmailTemplateException.of(TemplateErrorCode.TEMPLATE_PARSE_FAIL, e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
            response = EmailSmtpResponse.of(commandType, SendResultCode.RETRY, 701, e.getMessage());
        } catch (BusinessException e) {
            response = EmailSmtpResponse.of(commandType, SendResultCode.FAIL, 500, e.getErrorMessage());
        } finally {
            session.close();
            FileUtil.deleteFile(tempFile);
        }
        SendTargetResult result = uploadService.upload(SendTargetResult.of(receiver, response));
        return result;
    }
}
