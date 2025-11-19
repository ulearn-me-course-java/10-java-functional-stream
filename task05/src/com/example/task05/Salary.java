package com.example.task05;

public class Salary implements Sendable<Integer> {
    private final String from; // Имя организации
    private final String to;   // Имя получателя
    private final int salary;  // Сумма

    public Salary(String from, String to, int salary) {
        this.from = from;
        this.to = to;
        this.salary = salary;
    }

    public String getFrom() {
        return from;
    }

    @Override
    public String getTo() {
        return to;
    }

    @Override
    public Integer getContent() {
        return salary;
    }
}
