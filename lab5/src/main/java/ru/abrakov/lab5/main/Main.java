package ru.abrakov.lab5.main;

import ru.abrakov.lab5.cats.Cat;
import ru.abrakov.lab5.cats.MeowCounter;
import ru.abrakov.lab5.cats.MeowUtils;
import ru.abrakov.lab5.collections.Athlete;
import ru.abrakov.lab5.collections.DistinctLetterAnalyzer;
import ru.abrakov.lab5.collections.MirroredQueue;
import ru.abrakov.lab5.collections.MultathlonContest;
import ru.abrakov.lab5.collections.SortedListMerger;
import ru.abrakov.lab5.fractions.CachedFraction;
import ru.abrakov.lab5.fractions.Fraction;
import ru.abrakov.lab5.io.ConsoleInput;
import ru.abrakov.lab5.io.TextFileReader;
import ru.abrakov.lab5.streams.Line;
import ru.abrakov.lab5.streams.PersonStreamProcessor;
import ru.abrakov.lab5.streams.Point;
import ru.abrakov.lab5.streams.PointStreamProcessor;
import ru.abrakov.lab5.streams.Polyline;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    private final ConsoleInput input;
    private final String title;

    public Main() {
        this.input = new ConsoleInput();
        this.title = "Лабораторная работа № 5. Вариант 1";
    }

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");

        try {
            while (true) {
                printMenu();
                int choice = input.readIntInRange("Выберите пункт: ", 0, 8);
                if (choice == 0) {
                    System.out.println("Работа завершена.");
                    return;
                }

                try {
                    switch (choice) {
                        case 1 -> taskFraction();
                        case 2 -> taskCats();
                        case 3 -> taskSortedLists();
                        case 4 -> taskMultathlon();
                        case 5 -> taskLetters();
                        case 6 -> taskQueue();
                        case 7 -> taskPointStream();
                        case 8 -> taskPersonStream();
                        default -> {
                        }
                    }
                } catch (IllegalArgumentException exception) {
                    System.out.println("Ошибка: " + exception.getMessage());
                }
            }
        } catch (IllegalStateException exception) {
            System.out.println("\n" + exception.getMessage());
        }
    }

    private void printMenu() {
        System.out.println("\nВыберите задачу:");
        System.out.println("1. Задание 1. Дробь с кэшированием.");
        System.out.println("2. Задание 2. Количество мяуканий.");
        System.out.println("3. Задание 3. Вставка упорядоченного списка.");
        System.out.println("4. Задание 4. Три лучших участника многоборья.");
        System.out.println("5. Задание 5. Разные буквы в тексте.");
        System.out.println("6. Задание 6. Очередь по списку.");
        System.out.println("7. Задание 7, задача 1. Ломаная из точек.");
        System.out.println("8. Задание 7, задача 2. Группировка людей.");
        System.out.println("0. Выход.");
    }

    private void taskFraction() {
        section("Задание 1. Шаблоны", "Задача 1. Дробь");
        int numerator = input.readInt("Числитель: ");
        int denominator = readNonZeroInt("Знаменатель (не равен 0, отрицательный допустим): ");
        Fraction fraction = new Fraction(numerator, denominator);
        CachedFraction cachedFraction = new CachedFraction(fraction);
        System.out.println("Создана дробь: " + fraction);
        System.out.println("Версия с кэшированием: " + cachedFraction);

        System.out.println("Первое получение значения: " + cachedFraction.getValue());
        System.out.println("Количество вычислений: " + cachedFraction.getEvaluationCount());
        System.out.println("Повторное получение значения: " + cachedFraction.getValue());
        System.out.println("Количество вычислений: " + cachedFraction.getEvaluationCount());
        System.out.println("Значение находится в кэше: " + cachedFraction.isCacheValid());

        int newNumerator = input.readInt("Новый числитель: ");
        int newDenominator = readNonZeroInt("Новый знаменатель (не равен 0): ");
        cachedFraction.setFraction(newNumerator, newDenominator);
        System.out.println("Дробь после изменения: " + cachedFraction);
        System.out.println("Новое значение: " + cachedFraction.getValue());
        System.out.println("Количество вычислений: " + cachedFraction.getEvaluationCount());

        Fraction same = new Fraction(fraction.getNumerator(), fraction.getDenominator());
        int otherNumerator = fraction.getNumerator() == Integer.MAX_VALUE
                ? fraction.getNumerator() - 1
                : fraction.getNumerator() + 1;
        Fraction different = new Fraction(otherNumerator, fraction.getDenominator());
        System.out.println("Дробь " + fraction + " равна дроби " + same + ": " + fraction.equals(same));
        System.out.println("Дробь " + fraction + " равна дроби " + different + ": " + fraction.equals(different));
    }

    private void taskCats() {
        section("Задание 2. Структурные шаблоны", "Задача 1. Количество мяуканий");
        String catName = input.readText("Имя кота: ");
        Cat cat = new Cat(catName);
        MeowCounter counter = new MeowCounter(cat);
        MeowUtils utils = new MeowUtils();
        System.out.println("Создан " + cat);
        System.out.println("Прокси: " + counter);
        System.out.println("Класс: " + utils);

        int calls = input.readIntInRange("Сколько раз вызвать meowAll (от 1 до 20, для примера 5): ", 1, 20);
        for (int i = 0; i < calls; i++) {
            utils.meowAll(List.of(counter));
        }
        System.out.println("Кот мяукал " + counter.getMeowCount() + " раз.");
    }

    private void taskSortedLists() {
        section("Задание 3. Список", "Задача 3. Вставка упорядоченного списка");
        SortedListMerger merger = new SortedListMerger();
        System.out.println("Класс: " + merger);
        List<Integer> first = readSortedIntList("Первый упорядоченный список");
        List<Integer> second = readSortedIntList("Второй упорядоченный список");
        System.out.println("L1 до вставки: " + first);
        System.out.println("L2: " + second);
        merger.mergeIntoFirst(first, second);
        System.out.println("L1 после вставки: " + first);
        System.out.println("L2 не изменился: " + second);
    }

    private void taskMultathlon() {
        section("Задание 4. Мап", "Задача 3. Три лучших участника многоборья");
        MultathlonContest contest = new MultathlonContest();
        TextFileReader file = new TextFileReader("/task4_multathlon.txt");
        System.out.println("Класс: " + contest);
        System.out.println("Файл: " + file);

        List<Athlete> winners;
        try (BufferedReader reader = file.open()) {
            winners = contest.findWinners(reader);
        } catch (IOException exception) {
            System.out.println("Ошибка чтения файла: " + exception.getMessage());
            return;
        }

        System.out.println("Лучшие участники (с учетом равенства баллов):");
        for (Athlete athlete : winners) {
            System.out.println("  " + athlete);
        }
        System.out.println("Количество выведенных участников: " + winners.size());
    }

    private void taskLetters() {
        section("Задание 5. Сет", "Задача 7. Сколько разных букв встречается в тексте?");
        DistinctLetterAnalyzer analyzer = new DistinctLetterAnalyzer();
        TextFileReader file = new TextFileReader("/text.txt");
        System.out.println("Класс: " + analyzer);
        System.out.println("Файл: " + file);

        try {
            String text = file.readAll();
            Set<Character> letters = analyzer.findDistinctRussianLetters(text);
            System.out.println("Количество разных букв: " + letters.size());
            System.out.println("Буквы в алфавитном порядке: " + letters);
        } catch (IOException exception) {
            System.out.println("Ошибка чтения файла: " + exception.getMessage());
        }
    }

    private void taskQueue() {
        section("Задание 6. Очередь", "Задача 2. По списку построить очередь");
        List<Integer> values = input.readIntList(
                "Элементы списка через пробел (Enter — пустой список): ",
                0,
                100
        );
        MirroredQueue<Integer> queue = new MirroredQueue<>(values);
        System.out.println("Исходный список: " + values);
        System.out.println("Очередь: " + queue);
        System.out.println("Количество элементов: " + queue.size());
    }

    private void taskPointStream() {
        section("Задание 7. Стрим", "Задача 1. Ломаная");
        PointStreamProcessor processor = new PointStreamProcessor();
        System.out.println("Класс: " + processor);
        int pointCount = input.readIntInRange("Количество точек (от 2 до 50): ", 2, 50);
        List<Point> points = new ArrayList<>(pointCount);
        for (int i = 0; i < pointCount; i++) {
            System.out.println("Точка " + (i + 1) + ":");
            points.add(new Point(
                    input.readInt("  X: "),
                    input.readInt("  Y: ")
            ));
        }

        System.out.println("Исходный набор точек: " + points);
        Polyline polyline = processor.buildPolyline(points);
        System.out.println("Ломаная: " + polyline);
        List<Point> processedPoints = polyline.getPoints();
        Line line = new Line(processedPoints.get(0), processedPoints.get(processedPoints.size() - 1));
        System.out.println("Линия между крайними точками: " + line);
    }

    private void taskPersonStream() {
        section("Задание 7. Стрим", "Задача 2. Группировка людей по номеру");
        PersonStreamProcessor processor = new PersonStreamProcessor();
        TextFileReader file = new TextFileReader("/people.txt");
        System.out.println("Класс: " + processor);
        System.out.println("Файл: " + file);

        try (BufferedReader reader = file.open()) {
            Map<Integer, List<String>> grouped = processor.groupByNumber(reader);
            System.out.println("Строки без корректного номера пропущены.");
            System.out.println("Результат: " + grouped);
            for (Map.Entry<Integer, List<String>> entry : grouped.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        } catch (IOException exception) {
            System.out.println("Ошибка чтения файла: " + exception.getMessage());
        }
    }

    private int readNonZeroInt(String prompt) {
        while (true) {
            int value = input.readInt(prompt);
            if (value != 0) {
                return value;
            }
            System.out.println("Знаменатель не может быть равен нулю.");
        }
    }

    private List<Integer> readSortedIntList(String label) {
        while (true) {
            List<Integer> values = input.readIntList(
                    label + " (по возрастанию, через пробел; Enter — пустой список): ",
                    0,
                    100
            );
            boolean sorted = true;
            for (int i = 1; i < values.size(); i++) {
                if (values.get(i - 1) > values.get(i)) {
                    sorted = false;
                    break;
                }
            }
            if (sorted) {
                return values;
            }
            System.out.println("Список должен быть упорядочен по возрастанию.");
        }
    }

    private void section(String task, String subtask) {
        System.out.println("\n--------------------------------------------------");
        System.out.println(task);
        System.out.println(subtask);
        System.out.println("--------------------------------------------------");
    }

    @Override
    public String toString() {
        return title;
    }
}
