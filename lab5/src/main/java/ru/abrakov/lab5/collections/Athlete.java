package ru.abrakov.lab5.collections;

public class Athlete {
    private final String surname;
    private final String name;
    private final int[] scores;
    private final int total;

    public Athlete(String surname, String name, int[] scores) {
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Фамилия не должна быть пустой.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым.");
        }
        String cleanSurname = surname.trim();
        String cleanName = name.trim();
        if (cleanSurname.length() > 20) {
            throw new IllegalArgumentException("Фамилия не должна быть длиннее 20 символов.");
        }
        if (cleanName.length() > 15) {
            throw new IllegalArgumentException("Имя не должно быть длиннее 15 символов.");
        }
        if (scores == null || scores.length != 4) {
            throw new IllegalArgumentException("Нужно указать баллы по четырем видам спорта.");
        }

        this.surname = cleanSurname;
        this.name = cleanName;
        this.scores = scores.clone();
        int sum = 0;
        for (int score : this.scores) {
            if (score < 0 || score > 10) {
                throw new IllegalArgumentException("Балл должен быть от 0 до 10.");
            }
            sum += score;
        }
        this.total = sum;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getFullName() {
        return surname + " " + name;
    }

    public int[] getScores() {
        return scores.clone();
    }

    public int getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return getFullName() + " — сумма баллов: " + total;
    }
}
