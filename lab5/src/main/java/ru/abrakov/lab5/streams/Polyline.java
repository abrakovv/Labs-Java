package ru.abrakov.lab5.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public class Polyline {
    private final Point[] points;

    public Polyline(List<Point> points) {
        if (points == null) {
            throw new IllegalArgumentException("Список точек не должен быть null.");
        }
        if (points.size() < 2) {
            throw new IllegalArgumentException("Ломаная должна содержать не менее двух точек.");
        }
        this.points = new Point[points.size()];
        for (int i = 0; i < points.size(); i++) {
            Point point = points.get(i);
            if (point == null) {
                throw new IllegalArgumentException("Точки ломаной не должны быть null.");
            }
            this.points[i] = point;
        }
    }

    public Polyline(Point... points) {
        this(points == null ? null : Arrays.asList(points));
    }

    public List<Point> getPoints() {
        return new ArrayList<>(Arrays.asList(points));
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ", "Линия [", "]");
        for (Point point : points) {
            joiner.add(point.toString());
        }
        return joiner.toString();
    }
}
