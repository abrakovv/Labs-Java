package ru.abrakov.lab4.generics;

import java.util.Objects;

public class Storage<T> {
    private final T value;
    private final T alternative;

    public Storage(T value, T alternative) {
        if (alternative == null) {
            throw new IllegalArgumentException("Альтернативное значение не должно быть null.");
        }
        this.value = value;
        this.alternative = alternative;
    }

    public T get() {
        return value != null ? value : alternative;
    }

    public T getValue() {
        return value;
    }

    public T getAlternative() {
        return alternative;
    }

    @Override
    public String toString() {
        return "Хранилище{значение=" + Objects.toString(value, "null")
                + ", альтернатива=" + alternative + "}";
    }
}
