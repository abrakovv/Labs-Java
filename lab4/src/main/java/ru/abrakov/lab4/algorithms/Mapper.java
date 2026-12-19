package ru.abrakov.lab4.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Mapper {
    private final String name;

    public Mapper() {
        this.name = "Преобразование списка";
    }

    public <T, P> List<P> map(List<T> values, Function<T, P> function) {
        if (values == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        if (function == null) {
            throw new IllegalArgumentException("Функция преобразования не должна быть null.");
        }
        List<P> result = new ArrayList<>(values.size());
        for (T value : values) {
            result.add(function.apply(value));
        }
        return result;
    }

    @Override
    public String toString() {
        return name;
    }
}
