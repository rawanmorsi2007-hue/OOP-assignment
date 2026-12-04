public class Shape {
    public double area() {
        return 0;
    }

    public String name() {
        return "Shape";
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        Shape best = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i] != null && shapes[i].area() > best.area()) {
                best = shapes[i];
            }
        }
        return best;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String name() {
        return "Circle";
    }
}

class Square extends Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String name() {
        return "Square";
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String name() {
        return "Triangle";
    }
}
/*Method Overloading: Multiple methods in the same class (or inherited) sharing a name but having different parameter lists (count, types, or order).
 Resolved at compile time.
 Method Overriding: A subclass provides its own implementation of a method already defined with the same signature in a superclass.
  Resolved at runtime.*/