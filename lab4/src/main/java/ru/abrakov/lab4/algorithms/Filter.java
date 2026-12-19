package ru.abrakov.lab4.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Filter {
    private final String name;

    public Filter() {
        this.name = "Фильтрация списка";
    }

    public <T> List<T> filter(List<T> values, Predicate<T> condition) {
        if (values == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        if (condition == null) {
            throw new IllegalArgumentException("Условие фильтрации не должно быть null.");
        }
        List<T> result = new ArrayList<>(values.size());
        for (T value : values) {
            if (condition.test(value)) {
                result.add(value);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return name;
    }
}
