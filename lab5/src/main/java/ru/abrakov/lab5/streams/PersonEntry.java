package ru.abrakov.lab5.streams;

import java.util.Locale;

public class PersonEntry {
    private final String name;
    private final int number;

    public PersonEntry(String rawName, int number) {
        if (rawName == null || rawName.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым.");
        }
        String normalized = rawName.trim().toLowerCase(Locale.ROOT);
        this.name = Character.toUpperCase(normalized.charAt(0)) + normalized.substring(1);
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return name + ":" + number;
    }
}
