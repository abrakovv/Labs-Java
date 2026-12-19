package ru.abrakov.lab4.geometry;

import java.util.Objects;

public class Point3D extends Point2D {
    private int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public Point3D(Point3D other) {
        this(requirePoint(other).getX(), other.getY(), other.getZ());
    }

    private static Point3D requirePoint(Point3D point) {
        if (point == null) {
            throw new IllegalArgumentException("Точка не должна быть null.");
        }
        return point;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public void setCoordinates(int x, int y, int z) {
        super.setCoordinates(x, y);
        this.z = z;
    }

    @Override
    public Point3D copy() {
        return new Point3D(this);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Point3D point)) {
            return false;
        }
        return getX() == point.getX() && getY() == point.getY() && z == point.z;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY(), z);
    }

    @Override
    public String toString() {
        return "{" + getX() + "; " + getY() + "; " + z + "}";
    }
}
