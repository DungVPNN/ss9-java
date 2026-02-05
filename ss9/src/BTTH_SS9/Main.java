package BTTH_SS9;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Manager("Nguyễn Quản Lý", 1000, 500);
        Employee e2 = new Developer("Trần Lập Trình", 1000, 10);

        System.out.println(e1.getName() + " có lương: " + e1.getSalary());
        System.out.println(e2.getName() + " có lương: " + e2.getSalary());

        Employee e3 = new Employee("Lê Nhân Viên", 800);
        System.out.println(e3.getName() + " (có thưởng): " + e3.getSalary(200));
    }
}
