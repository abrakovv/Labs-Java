package ru.abrakov.lab4.io;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;
    private final String title;

    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
        this.title = "Консольный ввод";
    }

    public int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException exception) {
                System.out.println("Введите целое число.");
            }
        }
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Введите число от " + min + " до " + max + ".");
        }
    }

    public String readText(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Строка не должна быть пустой.");
        }
    }

    public String readNullableText(String prompt) {
        String value = readText(prompt);
        return value.equalsIgnoreCase("null") ? null : value;
    }

    public Integer readNullableInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line.equalsIgnoreCase("null")) {
                return null;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException exception) {
                System.out.println("Введите целое число или слово null.");
            }
        }
    }

    public List<Integer> readIntList(String prompt, int minCount, int maxCount) {
        while (true) {
            String line = readLine(prompt);
            if (line.isEmpty() && minCount == 0) {
                return new ArrayList<>();
            }
            String[] parts = line.isEmpty() ? new String[0] : line.split("[\\s,;]+");
            if (parts.length < minCount || parts.length > maxCount) {
                System.out.println("Количество чисел должно быть от " + minCount + " до " + maxCount + ".");
                continue;
            }
            List<Integer> result = new ArrayList<>(parts.length);
            boolean valid = true;
            for (String part : parts) {
                try {
                    result.add(Integer.parseInt(part));
                } catch (NumberFormatException exception) {
                    System.out.println("Значение \"" + part + "\" не является целым числом.");
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return result;
            }
        }
    }

    public List<String> readStringList(String prompt, int minCount, int maxCount) {
        int count = readIntInRange(
                prompt + " (количество строк, от " + minCount + " до " + maxCount + "): ",
                minCount,
                maxCount
        );
        List<String> result = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            result.add(readText("Строка " + (i + 1) + ": "));
        }
        return result;
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Ввод завершён.");
        }
        return scanner.nextLine().trim();
    }

    @Override
    public String toString() {
        return title;
    }
}
