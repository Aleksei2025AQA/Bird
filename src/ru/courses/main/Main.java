package ru.courses.main;

import ru.courses.bird.BirdDemo;
import ru.courses.geometry.GeometryDemo;
import ru.courses.points.PointsDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Главная программа ===\n");

        // 1. Демонстрация птиц
        System.out.println("1. Птицы:");
        BirdDemo birds = new BirdDemo();
        birds.demonstrate();

        // 2. Демонстрация геометрии
        System.out.println("\n2. Расчет площадей фигур:");
        GeometryDemo geometry = new GeometryDemo();
        geometry.demonstrate();

        // 3. Демонстрация точек
        System.out.println("\n3. Точки с характеристиками:");
        PointsDemo points = new PointsDemo();
        points.demonstrate();

        System.out.println("\n=== Программа завершена ===");
    }
}