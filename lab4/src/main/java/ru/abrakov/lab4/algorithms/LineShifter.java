package ru.abrakov.lab4.algorithms;

import ru.abrakov.lab4.geometry.Line;
import ru.abrakov.lab4.geometry.Point2D;

public class LineShifter {
    private final String name;

    public LineShifter() {
        this.name = "Сдвиг начала линии";
    }

    public <T extends Point2D> Line<T> shiftStart(Line<T> line) {
        if (line == null) {
            throw new IllegalArgumentException("Линия не должна быть null.");
        }
        T start = line.getStart();
        int x = start.getX();
        start.setX(x >= 0 ? x + 10 : x - 10);
        line.setStart(start);
        return line;
    }

    @Override
    public String toString() {
        return name;
    }
}
