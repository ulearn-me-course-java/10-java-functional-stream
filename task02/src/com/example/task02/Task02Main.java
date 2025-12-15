package com.example.task02;

import java.util.stream.IntStream;

public class Task02Main {

    public static void main(String[] args) {


        cycleGrayCode(2)
                .limit(10)
                .forEach(System.out::println);


    }
    // Число сдвигаем побитово вправо на 1. И исключающее или между исходным и получившимся числом

    public static IntStream cycleGrayCode(int n) {
        if (n < 1 || n > 16){
            throw new IllegalArgumentException("Неправильное n");
        }

        int limit = 1 << n; // 2 в степени n
        return IntStream.iterate(0, i -> (i + 1) % limit)
                .map(i -> i ^ (i >> 1)); // Преобразование в код грея

    }

}