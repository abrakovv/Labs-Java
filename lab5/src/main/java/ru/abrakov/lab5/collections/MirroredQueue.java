package ru.abrakov.lab5.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class MirroredQueue<T> {
    private final Deque<T> elements;
    private final String name;

    public MirroredQueue(List<T> source) {
        if (source == null) {
            throw new IllegalArgumentException("Исходный список не должен быть null.");
        }
        this.name = "Очередь по списку";
        this.elements = new ArrayDeque<>(source.size() * 2);
        for (T value : source) {
            if (value == null) {
                throw new IllegalArgumentException("Элементы очереди не должны быть null.");
            }
            elements.addLast(value);
        }
        for (int i = source.size() - 1; i >= 0; i--) {
            elements.addLast(source.get(i));
        }
    }

    public List<T> toList() {
        return new ArrayList<>(elements);
    }

    public int size() {
        return elements.size();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
