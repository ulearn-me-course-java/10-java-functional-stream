package com.example.task03;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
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


        Iterator<? extends T> it = stream.iterator();
        if (!it.hasNext()) {
            minMaxConsumer.accept(null, null);
            return;
        }

        T minN = it.next();
        T maxN = minN;

        while (it.hasNext()) {
            T val = it.next();
            if (order.compare(val, minN) < 0) minN = val;
            if (order.compare(val, maxN) > 0) maxN = val;
        }

        minMaxConsumer.accept(minN, maxN);
    }
}
