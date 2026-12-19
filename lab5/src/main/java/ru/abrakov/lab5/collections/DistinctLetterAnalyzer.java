package ru.abrakov.lab5.collections;

import java.util.Set;
import java.util.TreeSet;
import java.util.Comparator;

public class DistinctLetterAnalyzer {
    private static final String RUSSIAN_ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private final String name;

    public DistinctLetterAnalyzer() {
        this.name = "Разные буквы русского алфавита";
    }

    public Set<Character> findDistinctRussianLetters(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Текст не должен быть null.");
        }
        Set<Character> letters = new TreeSet<>(
                Comparator.comparingInt(RUSSIAN_ALPHABET::indexOf)
        );
        for (int i = 0; i < text.length(); i++) {
            char letter = Character.toLowerCase(text.charAt(i));
            if ((letter >= 'а' && letter <= 'я') || letter == 'ё') {
                letters.add(letter);
            }
        }
        return letters;
    }

    @Override
    public String toString() {
        return name;
    }
}
