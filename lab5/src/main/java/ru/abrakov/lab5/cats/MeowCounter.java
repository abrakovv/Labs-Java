package ru.abrakov.lab5.cats;

public class MeowCounter implements Meowable {
    private final Meowable target;
    private int meowCount;

    public MeowCounter(Meowable target) {
        if (target == null) {
            throw new IllegalArgumentException("Мяукающий объект не должен быть null.");
        }
        this.target = target;
        this.meowCount = 0;
    }

    @Override
    public void meow() {
        target.meow();
        meowCount++;
    }

    public int getMeowCount() {
        return meowCount;
    }

    @Override
    public String toString() {
        return target + " (мяуканий: " + meowCount + ")";
    }
}
