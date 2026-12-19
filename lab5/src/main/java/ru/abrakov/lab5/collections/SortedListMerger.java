package ru.abrakov.lab5.collections;

import java.util.ArrayList;
import java.util.List;

public class SortedListMerger {
    private final String name;

    public SortedListMerger() {
        this.name = "Вставка упорядоченного списка";
    }

    public <T extends Comparable<? super T>> List<T> mergeIntoFirst(List<T> first, List<T> second) {
        validate(first, "Первый список");
        validate(second, "Второй список");

        List<T> merged = new ArrayList<>(first.size() + second.size());
        int firstIndex = 0;
        int secondIndex = 0;
        while (firstIndex < first.size() && secondIndex < second.size()) {
            if (first.get(firstIndex).compareTo(second.get(secondIndex)) <= 0) {
                merged.add(first.get(firstIndex++));
            } else {
                merged.add(second.get(secondIndex++));
            }
        }
        while (firstIndex < first.size()) {
            merged.add(first.get(firstIndex++));
        }
        while (secondIndex < second.size()) {
            merged.add(second.get(secondIndex++));
        }

        first.clear();
        first.addAll(merged);
        return first;
    }

    private static <T extends Comparable<? super T>> void validate(List<T> list, String label) {
        if (list == null) {
            throw new IllegalArgumentException(label + " не должен быть null.");
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null) {
                throw new IllegalArgumentException(label + " не должен содержать null.");
            }
            if (i > 0 && list.get(i - 1).compareTo(list.get(i)) > 0) {
                throw new IllegalArgumentException(label + " должен быть упорядочен по возрастанию.");
            }
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
