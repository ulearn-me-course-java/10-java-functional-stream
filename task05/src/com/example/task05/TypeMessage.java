package com.example.task05;

public class TypeMessage<T> {

    final private String from;
    final private String to;
    final private T message;

    public TypeMessage(String from, String to, T message) {
        this.from = from;
        this.to = to;
        this.message = message;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public T getMessage() {
        return message;
    }
}
