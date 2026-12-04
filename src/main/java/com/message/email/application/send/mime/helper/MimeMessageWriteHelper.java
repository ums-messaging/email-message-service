package com.message.email.application.send.mime.helper;

import com.message.email.application.send.mime.writer.MimeWriter;
import com.message.email.domain.target.Receiver;
import freemarker.template.TemplateException;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.io.Writer;

@RequiredArgsConstructor
public abstract class MimeMessageWriteHelper implements MimeWriteHelper {
    private final MimeWriteHelper writer;

    @Override
    public Writer write(MimeWriter w, Receiver receiver) throws TemplateException, IOException {
        return writer.write(w, receiver);
    }
}
