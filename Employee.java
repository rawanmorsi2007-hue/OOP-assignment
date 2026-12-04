public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay() {
        return baseSalary;
    }

    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}

class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

class Intern extends Employee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2.0;
    }
}
/*A static field belongs to the class itself with a single shared copy across all instances,
 whereas an instance field belongs to each individual ⁠Object⁠, 
 giving every instance its own separate copy.*/