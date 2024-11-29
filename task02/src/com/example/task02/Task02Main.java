package com.example.task02;

import java.util.stream.IntStream;

public class Task02Main {

    public static void main(String[] args) {

        /*
        cycleGrayCode(2)
                .limit(10)
                .forEach(System.out::println);
        */

    }

    public static IntStream cycleGrayCode(int n) {
        if (n < 1 || n > 16) {
            throw new IllegalArgumentException("Bit count must be between 1 and 16.");
        }

        int size = calculateTwoRaisedTo(n);
        return IntStream.iterate(0, x -> (x + 1) % size) // "% size" is to cycle back to 0
                .map(Task02Main::calculateGrayCode);
    }

    private static int calculateTwoRaisedTo(int power) {
        return 1 << power; // 100, 1000, 10000, ...
    }

    private static int calculateGrayCode(int value) {
        return value ^ (value >> 1);
    }
}
