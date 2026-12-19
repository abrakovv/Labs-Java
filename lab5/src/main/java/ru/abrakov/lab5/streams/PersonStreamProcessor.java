package ru.abrakov.lab5.streams;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PersonStreamProcessor {
    private final String name;

    public PersonStreamProcessor() {
        this.name = "Группировка людей по номеру";
    }

    public Map<Integer, List<String>> groupByNumber(BufferedReader reader) throws IOException {
        if (reader == null) {
            throw new IllegalArgumentException("Поток чтения не должен быть null.");
        }
        try (Stream<String> lines = reader.lines()) {
            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .map(this::parseEntry)
                    .flatMap(Optional::stream)
                    .collect(Collectors.groupingBy(
                            PersonEntry::getNumber,
                            LinkedHashMap::new,
                            Collectors.mapping(PersonEntry::getName, Collectors.toList())
                    ));
        }
    }

    private Optional<PersonEntry> parseEntry(String line) {
        int separator = line.lastIndexOf(':');
        if (separator <= 0 || separator == line.length() - 1) {
            return Optional.empty();
        }
        String rawName = line.substring(0, separator).trim();
        String rawNumber = line.substring(separator + 1).trim();
        if (rawName.isEmpty() || rawNumber.isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(new PersonEntry(rawName, Integer.parseInt(rawNumber)));
        } catch (IllegalArgumentException exception) {
            return Optional.empty();
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
