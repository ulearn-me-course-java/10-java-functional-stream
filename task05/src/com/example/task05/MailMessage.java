package com.example.task05;

public class MailMessage extends TypeMessage<String> {

    public MailMessage(String from, String to, String content) {
        super(from, to, content);
    }

    public String getContent() {
        return super.getMessage();
    }
}
