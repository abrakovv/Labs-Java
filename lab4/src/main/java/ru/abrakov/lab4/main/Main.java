package ru.abrakov.lab4.main;

import ru.abrakov.lab4.algorithms.Collector;
import ru.abrakov.lab4.algorithms.Filter;
import ru.abrakov.lab4.algorithms.LineShifter;
import ru.abrakov.lab4.algorithms.Mapper;
import ru.abrakov.lab4.algorithms.Reducer;
import ru.abrakov.lab4.geometry.Line;
import ru.abrakov.lab4.geometry.Point2D;
import ru.abrakov.lab4.geometry.Point3D;
import ru.abrakov.lab4.generics.Storage;
import ru.abrakov.lab4.io.ConsoleInput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {
    private final ConsoleInput input;
    private final String title;

    public Main() {
        this.input = new ConsoleInput();
        this.title = "Лабораторная работа № 4. Вариант 1";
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
                int choice = input.readIntInRange("Выберите пункт: ", 0, 7);
                if (choice == 0) {
                    System.out.println("Работа завершена.");
                    return;
                }

                try {
                    switch (choice) {
                        case 1 -> taskStorage();
                        case 2 -> taskGenericLine();
                        case 3 -> taskShiftLine();
                        case 4 -> taskMap();
                        case 5 -> taskFilter();
                        case 6 -> taskReduce();
                        case 7 -> taskCollect();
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
        System.out.println("1. Задание 1, задача 2. Без null.");
        System.out.println("2. Задание 1, задача 5. Обобщенная линия.");
        System.out.println("3. Задание 2, задача 1. Сдвинуть линию.");
        System.out.println("4. Задание 3, задача 1. Функция.");
        System.out.println("5. Задание 3, задача 2. Фильтр.");
        System.out.println("6. Задание 3, задача 3. Сокращение.");
        System.out.println("7. Задание 3, задача 4. Коллекционирование.");
        System.out.println("0. Выход.");
    }

    private void taskStorage() {
        section("Задание 1. Обобщенные типы. Типовые переменные, <>", "Задача 2. Без null");
        System.out.println("Хранилище неизменяемо. Если значение равно null, возвращается альтернатива.");

        System.out.println("\nСлучай 1. Хранилище чисел: значение null, альтернатива 0.");
        Integer numberValue1 = input.readNullableInt("Значение (для условия введите null): ");
        int numberAlternative1 = input.readInt("Альтернатива (для условия введите 0): ");
        printStorage("Создано", new Storage<>(numberValue1, numberAlternative1));

        System.out.println("\nСлучай 2. Хранилище чисел: значение 99, альтернатива -1.");
        Integer numberValue2 = input.readNullableInt("Значение (для условия введите 99): ");
        int numberAlternative2 = input.readInt("Альтернатива (для условия введите -1): ");
        printStorage("Создано", new Storage<>(numberValue2, numberAlternative2));

        System.out.println("\nСлучай 3. Хранилище строк: значение null, альтернатива \"default\".");
        String textValue1 = input.readNullableText("Значение (для условия введите null): ");
        String textAlternative1 = input.readText("Альтернатива (для условия введите default): ");
        printStorage("Создано", new Storage<>(textValue1, textAlternative1));

        System.out.println("\nСлучай 4. Хранилище строк: значение \"hello\", альтернатива \"hello world\".");
        String textValue2 = input.readNullableText("Значение (для условия введите hello): ");
        String textAlternative2 = input.readText("Альтернатива (для условия введите hello world): ");
        printStorage("Создано", new Storage<>(textValue2, textAlternative2));
    }

    private void printStorage(String label, Storage<?> storage) {
        System.out.println(label + ": " + storage);
        System.out.println("Получено значение: " + storage.get());
    }

    private void taskGenericLine() {
        section("Задание 1. Обобщенные типы. Типовые переменные, <>", "Задача 5. Обобщенная линия");
        System.out.println("Тип точки задается при создании линии. Создадим линию с точками Point3D.");

        Line<Point3D> line = new Line<>(
                readPoint3D("Начальная точка"),
                readPoint3D("Конечная точка")
        );
        System.out.println("Линия: " + line);
        System.out.println("Начало: " + line.getStart());
        System.out.println("Конец: " + line.getEnd());
        System.out.println("Тип точки: " + line.getStart().getClass().getSimpleName());
    }

    private void taskShiftLine() {
        section(
                "Задание 2. Параметризации. Маски типов и их ограничения",
                "Задача 1. Сдвинуть линию"
        );
        LineShifter shifter = new LineShifter();
        System.out.println("Класс: " + shifter);
        System.out.println("Начало линии сдвигается на 10 единиц по X в сторону от нуля:");
        System.out.println("5 превращается в 15, -7 превращается в -17, 0 превращается в 10.");

        System.out.println("\nДвухмерная линия.");
        Line<Point2D> line2D = new Line<>(
                readPoint2D("Начальная точка"),
                readPoint2D("Конечная точка")
        );
        System.out.println("До сдвига: " + line2D);
        shifter.shiftStart(line2D);
        System.out.println("После сдвига: " + line2D);

        System.out.println("\nТрехмерная линия.");
        Line<Point3D> line3D = new Line<>(
                readPoint3D("Начальная точка"),
                readPoint3D("Конечная точка")
        );
        System.out.println("До сдвига: " + line3D);
        shifter.shiftStart(line3D);
        System.out.println("После сдвига: " + line3D);
    }

    private void taskMap() {
        section("Задание 3. Обобщенные методы. Автовывод типа", "Задача 1. Функция");
        Mapper mapper = new Mapper();
        System.out.println("Класс: " + mapper);

        System.out.println("\n1. Список строк преобразуется в список длин строк.");
        List<String> strings = input.readStringList("Список строк", 1, 100);
        List<Integer> lengths = mapper.map(strings, String::length);
        System.out.println("Исходный список: " + strings);
        System.out.println("Результат: " + lengths);

        System.out.println("\n2. Отрицательные числа заменяются модулями.");
        List<Integer> numbers = input.readIntList("Список целых чисел через пробел: ", 1, 100);
        List<Integer> absolutes = mapper.map(numbers, value -> Math.abs(value));
        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + absolutes);

        System.out.println("\n3. Список массивов преобразуется в список максимумов.");
        List<int[]> arrays = readArrays();
        List<Integer> maxima = mapper.map(arrays, array -> Arrays.stream(array).max().getAsInt());
        System.out.println("Максимумы массивов: " + maxima);
    }

    private void taskFilter() {
        section("Задание 3. Обобщенные методы. Автовывод типа", "Задача 2. Фильтр");
        Filter filter = new Filter();
        System.out.println("Класс: " + filter);

        System.out.println("\n1. Удаляются строки, в которых меньше трех символов.");
        List<String> strings = input.readStringList("Список строк", 1, 100);
        List<String> filteredStrings = filter.filter(strings, value -> value.length() >= 3);
        System.out.println("Исходный список: " + strings);
        System.out.println("Результат: " + filteredStrings);

        System.out.println("\n2. Удаляются все положительные элементы.");
        List<Integer> numbers = input.readIntList("Список целых чисел через пробел: ", 1, 100);
        List<Integer> nonPositive = filter.filter(numbers, value -> value <= 0);
        System.out.println("Исходный список: " + numbers);
        System.out.println("Результат: " + nonPositive);

        System.out.println("\n3. Остаются массивы без положительных элементов.");
        List<int[]> arrays = readArrays();
        List<int[]> withoutPositive = filter.filter(
                arrays,
                array -> Arrays.stream(array).noneMatch(value -> value > 0)
        );
        System.out.println("Исходные массивы:");
        printArrays(arrays);
        System.out.println("Результат:");
        printArrays(withoutPositive);
    }

    private void taskReduce() {
        section("Задание 3. Обобщенные методы. Автовывод типа", "Задача 3. Сокращение");
        Reducer reducer = new Reducer();
        Mapper mapper = new Mapper();
        System.out.println("Класс: " + reducer);
        System.out.println("Для пустого списка возвращается значение по умолчанию, ошибка не возникает.");

        System.out.println("\n1. Строки соединяются в одну строку.");
        List<String> strings = input.readStringList("Список строк (0 — пустой список)", 0, 100);
        String text = reducer.reduce(strings, String::concat, "");
        System.out.println("Исходный список: " + strings);
        System.out.println("Результат: \"" + text + "\"");

        System.out.println("\n2. Вычисляется сумма чисел.");
        List<Integer> numbers = input.readIntList(
                "Список целых чисел через пробел (Enter — пустой список): ",
                0,
                100
        );
        Integer sum = reducer.reduce(numbers, Integer::sum, 0);
        System.out.println("Исходный список: " + numbers);
        System.out.println("Сумма: " + sum);

        System.out.println("\n3. Считается общее количество элементов во вложенных списках.");
        int listCount = input.readIntInRange("Количество вложенных списков (0 — пустой список): ", 0, 20);
        List<List<Integer>> nestedLists = new ArrayList<>(listCount);
        for (int i = 0; i < listCount; i++) {
            nestedLists.add(input.readIntList(
                    "Элементы списка " + (i + 1) + " (Enter — пустой список): ",
                    0,
                    100
            ));
        }
        List<Integer> sizes = mapper.map(nestedLists, List::size);
        Integer total = reducer.reduce(sizes, Integer::sum, 0);
        System.out.println("Исходный список списков: " + nestedLists);
        System.out.println("Размеры вложенных списков: " + sizes);
        System.out.println("Общее количество элементов: " + total);
    }

    private void taskCollect() {
        section("Задание 3. Обобщенные методы. Автовывод типа", "Задача 4. Коллекционирование");
        Collector collector = new Collector();
        System.out.println("Класс: " + collector);

        System.out.println("\n1. Числа раскладываются на два подсписка: положительные и отрицательные.");
        List<Integer> numbers;
        while (true) {
            numbers = input.readIntList("Список целых чисел без нуля через пробел: ", 1, 100);
            if (!numbers.contains(0)) {
                break;
            }
            System.out.println("Ноль не относится ни к положительным, ни к отрицательным числам.");
        }
        List<List<Integer>> groups = collector.collect(
                numbers,
                () -> {
                    List<List<Integer>> result = new ArrayList<>();
                    result.add(new ArrayList<>());
                    result.add(new ArrayList<>());
                    return result;
                },
                (lists, value) -> (value > 0 ? lists.get(0) : lists.get(1)).add(value)
        );
        System.out.println("Положительные: " + groups.get(0));
        System.out.println("Отрицательные: " + groups.get(1));

        System.out.println("\n2. Строки раскладываются по подспискам с одинаковой длиной.");
        List<String> strings = input.readStringList("Список строк", 1, 100);
        List<List<String>> groupsByLength = collector.collect(
                strings,
                ArrayList::new,
                (lists, value) -> {
                    for (List<String> group : lists) {
                        if (group.get(0).length() == value.length()) {
                            group.add(value);
                            return;
                        }
                    }
                    List<String> group = new ArrayList<>();
                    group.add(value);
                    lists.add(group);
                }
        );
        System.out.println("Исходный список: " + strings);
        System.out.println("Подсписки по длине: " + groupsByLength);

        System.out.println("\n3. Строки собираются в набор без повторов.");
        List<String> repeatedStrings = input.readStringList("Список строк с возможными повторами", 1, 100);
        Set<String> unique = collector.collect(
                repeatedStrings,
                LinkedHashSet::new,
                Set::add
        );
        System.out.println("Исходный список: " + repeatedStrings);
        System.out.println("Набор: " + unique);
        System.out.println("Количество элементов: " + unique.size());
    }

    private List<int[]> readArrays() {
        int arrayCount = input.readIntInRange("Количество массивов (от 1 до 20): ", 1, 20);
        List<int[]> arrays = new ArrayList<>(arrayCount);
        for (int i = 0; i < arrayCount; i++) {
            List<Integer> values = input.readIntList(
                    "Элементы массива " + (i + 1) + " через пробел: ",
                    1,
                    100
            );
            int[] array = new int[values.size()];
            for (int j = 0; j < values.size(); j++) {
                array[j] = values.get(j);
            }
            arrays.add(array);
        }
        return arrays;
    }

    private void printArrays(List<int[]> arrays) {
        for (int[] array : arrays) {
            System.out.println("  " + Arrays.toString(array));
        }
        if (arrays.isEmpty()) {
            System.out.println("  []");
        }
    }

    private Point2D readPoint2D(String label) {
        System.out.println(label + ":");
        return new Point2D(
                input.readInt("  X: "),
                input.readInt("  Y: ")
        );
    }

    private Point3D readPoint3D(String label) {
        System.out.println(label + ":");
        return new Point3D(
                input.readInt("  X: "),
                input.readInt("  Y: "),
                input.readInt("  Z: ")
        );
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
