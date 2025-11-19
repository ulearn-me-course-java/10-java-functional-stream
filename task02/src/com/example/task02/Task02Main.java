package com.example.task02;

import java.util.stream.IntStream;

public class Task02Main {

    public static void main(String[] args) {
        cycleGrayCode(2)
                .limit(10)
                .forEach(System.out::println);
    }

    public static IntStream cycleGrayCode(int n) {
        if (n < 1 || n > 16) {
            throw new IllegalArgumentException();
        }

        // количество кодов Грея (2^n)
        final int N = 1 << n;

        return IntStream.iterate(0, i -> (i + 1) % N)
                .map(i -> i ^ (i >> 1));
    }

}
