package BTTH_SS9;

public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getSalary() {
        return baseSalary;
    }

    public double getSalary(int bonus) {
        return baseSalary + bonus;
    }

    public String getName() {
        return name;
    }
}
