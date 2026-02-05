package B5_SS9;

public class B5_SS9_JAVA {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new OfficeEmployee("Nguyễn Văn A", 1000);
        employees[1] = new ProductionEmployee("Trần Văn B", 500, 2);
        employees[2] = new OfficeEmployee("Lê Thị C", 1200);

        double total = 0;
        System.out.println("--- DANH SÁCH CHI TRẢ LƯƠNG ---");

        for (Employee e : employees) {
            if (e != null) {
                double salary = e.calculateSalary();
                System.out.println("Nhân viên: " + e.getName() + " | Lương: $" + salary);
                total += salary;
            }
        }

        System.out.println("-------------------------------");
        System.out.println("TỔNG CỘNG: $" + total);
    }
}
