package ru.abrakov.lab5.collections;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MultathlonContest {
    private final String name;

    public MultathlonContest() {
        this.name = "Три лучших участника многоборья";
    }

    public List<Athlete> findWinners(BufferedReader reader) throws IOException {
        if (reader == null) {
            throw new IllegalArgumentException("Поток чтения не должен быть null.");
        }

        String header;
        do {
            header = reader.readLine();
            if (header == null) {
                throw new IllegalArgumentException("Файл не должен быть пустым.");
            }
        } while (header.isBlank());

        int participantCount;
        try {
            participantCount = Integer.parseInt(header.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Первая строка должна содержать количество участников.");
        }
        if (participantCount < 1 || participantCount > 100) {
            throw new IllegalArgumentException("Количество участников должно быть от 1 до 100.");
        }

        List<Athlete> athletes = new ArrayList<>(participantCount);
        for (int participantIndex = 0; participantIndex < participantCount; participantIndex++) {
            String line;
            do {
                line = reader.readLine();
                if (line == null) {
                    throw new IllegalArgumentException(
                            "В файле меньше " + participantCount + " участников."
                    );
                }
            } while (line.isBlank());

            String[] parts = line.trim().split("\\s+");
            if (parts.length != 6) {
                throw new IllegalArgumentException(
                        "Участник №" + (participantIndex + 1)
                                + ": ожидались фамилия, имя и четыре балла."
                );
            }

            int[] scores = new int[4];
            try {
                for (int i = 0; i < scores.length; i++) {
                    scores[i] = Integer.parseInt(parts[2 + i]);
                }
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException(
                        "Участник №" + (participantIndex + 1) + ": баллы должны быть целыми числами."
                );
            }

            try {
                athletes.add(new Athlete(parts[0], parts[1], scores));
            } catch (IllegalArgumentException exception) {
                throw new IllegalArgumentException(
                        "Участник №" + (participantIndex + 1) + ": " + exception.getMessage(),
                        exception
                );
            }
        }

        Map<Integer, List<Athlete>> byTotal = new TreeMap<>(Comparator.reverseOrder());
        for (Athlete athlete : athletes) {
            byTotal.computeIfAbsent(athlete.getTotal(), key -> new ArrayList<>()).add(athlete);
        }

        List<Athlete> winners = new ArrayList<>();
        int taken = 0;
        for (Map.Entry<Integer, List<Athlete>> entry : byTotal.entrySet()) {
            if (taken >= 3) {
                break;
            }
            winners.addAll(entry.getValue());
            taken += entry.getValue().size();
        }
        return winners;
    }

    @Override
    public String toString() {
        return name;
    }
}
