package com.example.task05;

public abstract class MessageBase<T> implements Message<T> {
    protected final String from;
    protected final String to;
    protected final T content;

    protected MessageBase(String from, String to, T content) {
        this.from = from;
        this.to = to;
        this.content = content;
    }

    @Override
    public String getFrom() {
        return from;
    }

    @Override
    public String getTo() {
        return to;
    }

    @Override
    public T getContent() {
        return content;
    }
}
