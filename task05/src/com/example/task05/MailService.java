package com.example.task05;

import java.util.*;
import java.util.function.Consumer;

public class MailService<T> implements Consumer<Message<T>> {
    Map<String, List<T>> mailBox = new HashMap<String, List<T>>() {
        @Override
        public List<T> get(Object key) {
            return super.getOrDefault(key, Collections.emptyList());
        }
    };

    public MailService() {
    }

    public Map<String, List<T>> getMailBox() {
        return mailBox;
    }

    @Override
    public void accept(Message<T> mailMessage) {
        String sender = mailMessage.getTo();
        List<T> messages = mailBox.computeIfAbsent(sender, list -> new ArrayList<>());

        messages.add(mailMessage.getContent());
    }
}