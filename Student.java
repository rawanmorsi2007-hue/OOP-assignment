public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.grade = grade;
    }

    public boolean isPassing() {
        return grade >= 10;
    }
}
/*Encapsulation is bundling data and methods while restricting direct access to internal fields, exposing controlled access (e.g., getters and setters).
1. Data Validation / Safety: Invalid values can be rejected before mutating state.
2. Maintainability: Internal implementation details can evolve without breaking external callers*/