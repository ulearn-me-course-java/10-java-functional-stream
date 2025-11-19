package com.example.task03;

import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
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

        // 1. Получаем Iterator из Stream. Это терминальная/потребляющая операция.
        Iterator<? extends T> iterator = stream.iterator();

        T min = null;
        T max = null;

        // 2. Инициализация: Если стрим не пуст, берем первый элемент.
        if (iterator.hasNext()) {
            T firstElement = iterator.next();
            min = firstElement;
            max = firstElement;
        }

        // 3. Обход: Проходим по оставшимся элементам, обновляя min и max.
        while (iterator.hasNext()) {
            T currentElement = iterator.next();

            // Сравниваем с max
            // order.compare(a, b) > 0 означает, что 'a' больше 'b'
            if (order.compare(currentElement, max) > 0) max = currentElement;


            // Сравниваем с min
            // order.compare(a, b) < 0 означает, что 'a' меньше 'b'
            if (order.compare(currentElement, min) < 0) min = currentElement;
        }
        minMaxConsumer.accept(min, max);
    }
}
