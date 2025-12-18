package ru.courses.geometry;

public class Square implements HasArea {
    private Point topLeft;
    private double side;

    public Square(Point topLeft, double side) {
        this.topLeft = topLeft;
        this.side = side;
    }

    public double getArea() {
        return side * side;
    }
}
