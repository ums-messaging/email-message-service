package com.message.email.adaptor.out.smtp.model;


import com.github.f4b6a3.tsid.TsidCreator;
import com.message.email.common.code.send.SmtpCommandType;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public record SmtpSessionInfo(
        Long sessionId,
        String domain,
        SendReader reader,
        SendWriter os
) implements AutoCloseable {
    public static SmtpSessionInfo of(String domain)  {
        return new SmtpSessionInfo(
                TsidCreator.getTsid().toLong(),
                domain,
                new SendReader(),
                new SendWriter()
        );
    }

    public void close() {
//        try {
//            if(socket != null) socket.close();
            if(reader != null) reader.close();
            if(os != null) os.close();
            sleep(200);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }
    public void connect() {
        sleep(300);
    }

    private void sleep(long sleepMs) {
        try {
            Thread.sleep(sleepMs);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void queryHelo(String ehlo) {
        sendCommand(SmtpCommandType.EHLO.toCommand(ehlo));

//        while(true) {
//            String readLine = readLine();
//            if(!StringUtils.hasText(readLine.trim())) {
//                break;
//            }
//            System.out.println("helo = " + readLine);
//            expect(220);
//        }
    }

    public boolean isConnect() {
        String readLine = readLine();
        if(readLine.startsWith("220")) {
            return true;
        }
        return false;
    }

    public void sendCommand(SmtpCommandType command, String ehlo) {
        sendCommand(command.value()+ehlo);
    }

    public void sendCommand(String command)  {
//       try {
           this.os.write(command.getBytes(StandardCharsets.UTF_8));
           this.os.write("\r\n".getBytes(StandardCharsets.UTF_8));
           this.os.flush();
//       } catch (IOException e) {

//       }
    }
    public void sendCommand(SmtpCommandType command) throws IOException {
        sendCommand(command.description());
    }

    public void sendRset() throws IOException {
        sendCommand("RSET");
    }

    public String readLine()  {
//        try {
            String readLine = reader.readLine();
//            System.out.println(readLine);
            return readLine;
//        } catch (IOException e) {
//            throw new IllegalArgumentException(e);
//        }
    }

    public void expect(int code) {
        String readLine = readLine();
//        if(!readLine.startsWith(String.valueOf(code))) {
//            throw new IllegalArgumentException("Send Error : " + readLine);
//        }
    }
}
