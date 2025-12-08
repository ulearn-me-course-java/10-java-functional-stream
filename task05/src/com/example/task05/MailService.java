package com.example.task05;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Consumer;

public class MailService<T> implements Consumer<TypeMessage<T>> {

    Map<String, List<T>> mailBox = new HashMap<String, List<T>>() {
        @Override
        public List<T> get(Object key) {
            List<T> list = super.get(key);
            if (list == null) return new ArrayList<>();
            return list;
        }
    };

    @Override
    public void accept(TypeMessage<T> message) {
        String to = message.getTo();
        T m = message.getMessage();
        mailBox.computeIfAbsent(to, key -> new ArrayList<>()).add(m);
    }

    public Map<String, List<T>> getMailBox() {
        return mailBox;
    }
}
