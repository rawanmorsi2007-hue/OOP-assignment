public class Main {
    public static void main(String[] args) {
        System.out.println("=== Q1: BankAccount ===");
        BankAccount acc = new BankAccount("ACC101", "Rawan", 500);
        acc.deposit(200);
        acc.withdraw(150);
        acc.printDetails();

        System.out.println("\n=== Q2: Rectangle ===");
        Rectangle rect = new Rectangle(4, 5);
        System.out.println("Area: " + rect.area());
        System.out.println("Perimeter: " + rect.perimeter());
        rect.scale(2);
        System.out.println("Scaled Area: " + rect.area());

        System.out.println("\n=== Q3: Student ===");
        Student st = new Student("Rawan", 20, 16);
        System.out.println("Name: " + st.getName());
        System.out.println("Passing: " + st.isPassing());

        System.out.println("\n=== Q4: Employee / Manager / Intern ===");
        Employee mgr = new Manager("Mona", 1000, 250);
        Employee intern = new Intern("Ali", 1000);
        mgr.describe();
        intern.describe();

        System.out.println("\n=== Q5: Shape ===");
        Shape[] shapes = { new Circle(3), new Square(4), new Triangle(6, 5) };
        Shape big = Shape.largest(shapes);
        System.out.println("Largest: " + big.name() + " (Area = " + big.area() + ")");
    }
}