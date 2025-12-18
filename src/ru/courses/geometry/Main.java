package ru.courses.geometry;

public class Main {

    public static double sumAllAreas(HasArea[] shapes) {
        double total = 0;
        for (HasArea shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public static void main(String[] args) {
        HasArea[] figures = {
                new Circle(new Point(0, 0), 5),
                new Circle(new Point(10, 10), 3),
                new Square(new Point(2, 2), 4),
                new Square(new Point(20, 20), 6)
        };

        double totalArea = sumAllAreas(figures);
        System.out.println("Общая площадь всех фигур: " + totalArea);
    }
}