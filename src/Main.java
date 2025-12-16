public class Main {
    public static void main(String[] args) {
        Circle circle1 = new Circle(new Point(0, 0), 5);
        Circle circle2 = new Circle(new Point(10, 10), 3);
        Square square1 = new Square(new Point(0, 0), 4);
        Square square2 = new Square(new Point(5, 5), 6);
        Rectangle rect = new Rectangle(new Point(0, 0), 3, 4);

        double totalArea = sumAllAreas(circle1, circle2, square1, square2, rect);
        System.out.println("Общая площадь: " + totalArea);
    }

    public static double sumAllAreas(Object... shapes) {
        double total = 0;
        for (Object shape : shapes) {
            if (shape instanceof Circle) {
                total += ((Circle) shape).getArea();
            } else if (shape instanceof Square) {
                total += ((Square) shape).getArea();
            } else if (shape instanceof Rectangle) {
                total += ((Rectangle) shape).getArea();
            }
        }
        return total;
    }
}