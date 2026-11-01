package Bai1;

interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Triangle implements Shape {
    private final double base;
    private final double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}

class Circle implements Shape {
    private static final double PI = 3.14159;

    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return PI * radius * radius;
    }
}

class AreaCalculator {
    public double getArea(String shapeType, double a, double b) {
        Shape shape;

        switch (shapeType) {
            case "rectangle":
                shape = new Rectangle(a, b);
                break;
            case "triangle":
                shape = new Triangle(a, b);
                break;
            case "circle":
                shape = new Circle(a);
                break;
            default:
                return -1;
        }

        return shape.getArea();
    }

    public static void main(String[] args) {
        Shape shape = new Rectangle(4, 5);
        System.out.println(shape.getArea());
    }

}



