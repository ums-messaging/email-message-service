package com.message.email.application.send.mime.helper;

import com.message.email.application.send.mime.writer.MimeWriter;
import com.message.email.domain.target.Receiver;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.Writer;

public interface MimeWriteHelper {
    Writer write(MimeWriter writer, Receiver receiver) throws IOException, TemplateException;
}
