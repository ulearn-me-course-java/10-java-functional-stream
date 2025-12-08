package com.example.task03;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Task03Main {

    public static void main(String[] args) {

        findMinMax(
                Stream.of(2, 9, 5, 4, 8, 1, 3),
                Integer::compareTo,
                (min, max) ->
                        System.out.println("min: " + min + " / max: " + max)
        );
    }

    public static <T> void findMinMax(
            Stream<? extends T> stream,
            Comparator<? super T> order,
            BiConsumer<? super T, ? super T> minMaxConsumer) {

        Iterator<? extends T> iterator = stream.iterator();

        T min = null;
        T max = null;

        if (iterator.hasNext()) {
            min = iterator.next();
            max = min;
        }

        while (iterator.hasNext()) {
            T a = iterator.next();

            int compMin = order.compare(a, min);
            int compMax = order.compare(a, max);

            if (compMin <= 0) {
                min = a;
            }
            if (compMax >= 0) {
                max = a;
            }
        }

        minMaxConsumer.accept(min, max);
        // your implementation here
    }
}
