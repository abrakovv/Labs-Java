package ru.abrakov.lab5.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class TextFileReader {
    private final String resourceName;

    public TextFileReader(String resourceName) {
        if (resourceName == null || resourceName.isBlank()) {
            throw new IllegalArgumentException("Имя файла не должно быть пустым.");
        }
        if (!resourceName.startsWith("/")) {
            throw new IllegalArgumentException("Имя файла должно начинаться с символа /.");
        }
        this.resourceName = resourceName;
    }

    public BufferedReader open() throws IOException {
        InputStream stream = TextFileReader.class.getResourceAsStream(resourceName);
        if (stream == null) {
            throw new IOException("Файл " + resourceName + " не найден.");
        }
        return new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
    }

    public String readAll() throws IOException {
        StringBuilder result = new StringBuilder();
        try (BufferedReader reader = open()) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line).append('\n');
            }
        }
        return result.toString();
    }

    @Override
    public String toString() {
        return "Текстовый файл " + resourceName;
    }
}
