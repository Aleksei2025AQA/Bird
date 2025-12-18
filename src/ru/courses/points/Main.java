package ru.courses.points;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(new Coordinate(3), new Color("красный"));
        Point p2 = new Point(new Coordinate(4, 2, 5), new Time("11:00"));
        Point p3 = new Point(new Coordinate(7, 7), new Time("15:35"), new Color("желтый"));

        System.out.println("Созданы точки с разными комбинациями характеристик:");
        System.out.println("- Точка 1: координата " + p1.getCoordinate().getX() + ", цвет " + p1.getColor().getColor());
        System.out.println("- Точка 2: координаты (" + p2.getCoordinate().getX() + "," +
                p2.getCoordinate().getY() + "," + p2.getCoordinate().getZ() + "), время " + p2.getTime().getTime());
        System.out.println("- Точка 3: координаты (" + p3.getCoordinate().getX() + "," +
                p3.getCoordinate().getY() + "), время " + p3.getTime().getTime() + ", цвет " + p3.getColor().getColor());
    }
}
