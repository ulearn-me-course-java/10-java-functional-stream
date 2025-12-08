package com.example.task03;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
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
        if (stream == null || order == null || minMaxConsumer == null) {
            throw new NullPointerException();
        }

        Iterator<? extends T> iterator = stream.iterator();

        T maxElement = null;
        T minElement = null;

        if(iterator.hasNext())
        {   T firstElement = iterator.next();
            maxElement = firstElement;
            minElement = firstElement;
        }

        while (iterator.hasNext()){
            T currentElement = iterator.next();
            if (order.compare(currentElement,maxElement)>0)
                maxElement = currentElement;
            if (order.compare(currentElement,minElement)<0)
                minElement = currentElement;
        }

        minMaxConsumer.accept(minElement,maxElement);
    }
}
