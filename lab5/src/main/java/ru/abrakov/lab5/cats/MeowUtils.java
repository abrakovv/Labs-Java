package ru.abrakov.lab5.cats;

import java.util.Collection;

public class MeowUtils {
    private final String name;

    public MeowUtils() {
        this.name = "Вызов мяуканья";
    }

    public void meowAll(Collection<? extends Meowable> meowers) {
        if (meowers == null) {
            throw new IllegalArgumentException("Набор мяукающих объектов не должен быть null.");
        }
        for (Meowable meower : meowers) {
            if (meower == null) {
                throw new IllegalArgumentException("Мяукающий объект не должен быть null.");
            }
            meower.meow();
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
