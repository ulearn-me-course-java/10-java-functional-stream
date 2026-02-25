package com.example.task05;

public interface SendMail<T> {
    String getFrom();
    String getTo();
    T getContent();
}
