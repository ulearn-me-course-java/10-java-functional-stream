package com.example.task02;

import java.util.stream.IntStream;

public class Task02Main {

    public static void main(String[] args) {

        cycleGrayCode(2)
                .limit(10)
                .forEach(System.out::println);

    }

    public static IntStream cycleGrayCode(int n) {
        int max = 1 << n; // 2^n
        if(n > 16 || n < 1)
            throw new IllegalArgumentException();
        return IntStream.iterate(0, i -> (i + 1) % max).map( i -> i ^ (i >> 1));

    }

}
