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
            throw new IllegalArgumentException("n должно быть от 1 до 16");
        }

        int totalNumbers = 1 << n;
        int[] grayCodes = new int[totalNumbers];

        for (int i = 0; i < totalNumbers; i++) {
            grayCodes[i] = i ^ (i >> 1);
        }

        return IntStream.iterate(0, i -> (i + 1) % totalNumbers)
                .map(i -> grayCodes[i]);
    }

}
