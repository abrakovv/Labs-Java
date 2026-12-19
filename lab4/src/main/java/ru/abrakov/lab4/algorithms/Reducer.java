package ru.abrakov.lab4.algorithms;

import java.util.List;
import java.util.function.BinaryOperator;

public class Reducer {
    private final String name;

    public Reducer() {
        this.name = "Сокращение списка";
    }

    public <T> T reduce(List<T> values, BinaryOperator<T> operation, T identity) {
        if (values == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        if (operation == null) {
            throw new IllegalArgumentException("Способ сведения не должен быть null.");
        }
        if (identity == null) {
            throw new IllegalArgumentException("Значение по умолчанию не должно быть null.");
        }
        T result = identity;
        for (T value : values) {
            result = operation.apply(result, value);
            if (result == null) {
                throw new IllegalArgumentException("Результат сведения не должен быть null.");
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return name;
    }
}
