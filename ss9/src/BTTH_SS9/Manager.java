package BTTH_SS9;

public class Manager extends Employee {
    private double responsibilityAllowance;
    public Manager(String name, double baseSalary, double allowance) {
        super(name, baseSalary);
        this.responsibilityAllowance = allowance;
    }

    @Override
    public double getSalary() {
        return super.getSalary() + responsibilityAllowance;
    }
}
