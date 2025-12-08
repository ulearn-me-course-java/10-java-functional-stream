package com.example.task02;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Task02Main {

    public static void main(String[] args) {


        cycleGrayCode(3)
                .limit(10)
                .forEach(System.out::println);


    }

    public static IntStream cycleGrayCode(int n) {

        if (n > 16 || n < 1){
            throw new IllegalArgumentException();
        }
        return IntStream.iterate(0, t -> (t + 1) % (int)Math.pow(2, n)
                ).map(f -> f ^ (f >> 1)); // your implementation here

    }

}
