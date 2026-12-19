package ru.abrakov.lab4.geometry;

public class Line<T extends Point2D> {
    private T start;
    private T end;

    public Line(T start, T end) {
        this.start = copyPoint(requirePoint(start));
        this.end = copyPoint(requirePoint(end));
    }

    private static <T extends Point2D> T requirePoint(T point) {
        if (point == null) {
            throw new IllegalArgumentException("Точка линии не должна быть null.");
        }
        return point;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Point2D> T copyPoint(T point) {
        return (T) point.copy();
    }

    public T getStart() {
        return copyPoint(start);
    }

    public T getEnd() {
        return copyPoint(end);
    }

    public void setStart(T start) {
        this.start = copyPoint(requirePoint(start));
    }

    public void setEnd(T end) {
        this.end = copyPoint(requirePoint(end));
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
