package ru.abrakov.lab4.algorithms;

import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class Collector {
    private final String name;

    public Collector() {
        this.name = "Сборка коллекции";
    }

    public <T, R, P extends Collection<R>> P collect(
            List<T> values,
            Supplier<P> factory,
            BiConsumer<P, T> accumulator
    ) {
        if (values == null) {
            throw new IllegalArgumentException("Список не должен быть null.");
        }
        if (factory == null) {
            throw new IllegalArgumentException("Способ создания коллекции не должен быть null.");
        }
        if (accumulator == null) {
            throw new IllegalArgumentException("Способ передачи значений не должен быть null.");
        }
        P result = factory.get();
        if (result == null) {
            throw new IllegalArgumentException("Способ создания коллекции вернул null.");
        }
        for (T value : values) {
            accumulator.accept(result, value);
        }
        return result;
    }

    @Override
    public String toString() {
        return name;
    }
}
