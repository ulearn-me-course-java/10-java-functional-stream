package com.example.task05;

import java.util.*;
import java.util.function.Consumer;

public class MailService<T> implements Consumer<Sendable<T>> {

    // Почтовый ящик: Получатель -> Список содержимого T
    private final Map<String, List<T>> mailBox;

    public MailService() {
        // Инициализируем Map с использованием HashMap.
        // Используем Collectors.groupingBy, чтобы упростить обработку в accept,
        // но здесь достаточно обычной HashMap.
        this.mailBox = new HashMap<>();
    }

    public Map<String, List<T>> getMailBox() {
        // Мы возвращаем Map, которая перехватывает вызов get(key)
        // и возвращает пустой список, если ключ отсутствует, вместо null.

        return new AbstractMap<String, List<T>>() {
            @Override
            public List<T> get(Object key) {
                if (mailBox.containsKey(key)) {
                    return mailBox.get(key);
                }
                // если ключ не существует, возвращаем пустой список (вместо null).
                return Collections.emptyList();
            }

            // минимальный набор для AbstractMap)
            @Override
            public Set<Entry<String, List<T>>> entrySet() {
                return mailBox.entrySet();
            }
        };
    }

    // Реализация Consumer.accept для обработки одного элемента (сообщения/зарплаты)
    @Override
    public void accept(Sendable<T> item) {
        String recipient = item.getTo();
        T content = item.getContent();

        // Если получателя нет в Map, добавляем его с новым списком.
        // В противном случае, получаем список и добавляем в него.

        // Map.computeIfAbsent — самый чистый способ для такой логики
        this.mailBox.computeIfAbsent(recipient, k -> new ArrayList<>())
                .add(content);
    }
}
