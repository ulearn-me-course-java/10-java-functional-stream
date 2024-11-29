package com.example.task05;

public class MailMessage extends MessageBase<String> {
    protected MailMessage(String from, String to, String content) {
        super(from, to, content);
    }
}
