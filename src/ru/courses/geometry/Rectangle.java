package ru.courses.geometry;

public class Rectangle implements HasArea {
    private Point topLeft;
    private double width;
    private double height;

    public Rectangle(Point topLeft, double width, double height) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }
}
