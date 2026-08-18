abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    private final double radius = 5;

    @Override
    void area() {
        double result = Math.PI * radius * radius;
        System.out.println("Area of circle: " + result);
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Shape shape = new Circle();
        shape.area();
    }
}
