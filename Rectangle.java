public class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
        this(1.0, 1.0);
    }

    public Rectangle(double side) {
        this(side, side);
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    public void scale(double fx, double fy) {
        width *= fx;
        height *= fy;
    }
}
/*A Constructor is a special block invoked automatically when an ⁠Object⁠ is created to initialize its state.
1. Name: A constructor must have the exact same name as the class, whereas a method can have any valid name.
2. Return Type: A constructor has no return type (not even ⁠void⁠), whereas a method must declare a return type or ⁠void⁠.*/