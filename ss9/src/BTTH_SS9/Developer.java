package BTTH_SS9;

public class Developer extends Employee{
    private int overtimeHours;

    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double getSalary() {
        return super.getSalary() + (overtimeHours * 20);
    }
}
