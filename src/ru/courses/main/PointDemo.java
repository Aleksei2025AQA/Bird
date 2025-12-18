package ru.courses.main;

import ru.courses.geometry.Point;

public class PointDemo {
    public static void main(String[] args) {
        Point ourPoint = new Point(10, 20);
        System.out.println("ru.courses.geometry.Point: (" +
                ourPoint.x + ", " + ourPoint.y + ")");

        java.awt.Point awtPoint = new java.awt.Point(30, 40);
        System.out.println("java.awt.Point: (" +
                awtPoint.x + ", " + awtPoint.y + ")");
    }
}