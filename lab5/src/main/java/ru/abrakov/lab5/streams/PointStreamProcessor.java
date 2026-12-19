package ru.abrakov.lab5.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PointStreamProcessor {
    private final String name;

    public PointStreamProcessor() {
        this.name = "Сборка ломаной из точек";
    }

    public Polyline buildPolyline(List<Point> source) {
        if (source == null) {
            throw new IllegalArgumentException("Список точек не должен быть null.");
        }
        for (Point point : source) {
            if (point == null) {
                throw new IllegalArgumentException("Список точек не должен содержать null.");
            }
        }

        return source.stream()
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX).thenComparingInt(Point::getY))
                .map(point -> new Point(point.getX(), Math.abs(point.getY())))
                .collect(Collectors.collectingAndThen(Collectors.toList(), Polyline::new));
    }

    @Override
    public String toString() {
        return name;
    }
}
