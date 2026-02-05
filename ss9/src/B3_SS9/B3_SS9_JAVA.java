package B3_SS9;

public class B3_SS9_JAVA {
    public static void main(String[] args) {
        System.out.println("--- Khởi tạo đối tượng Manager ---");
        Manager mng = new Manager("Trần Thị B", 1500, "Phòng Kỹ Thuật");

        System.out.println("\n--- Thông tin chi tiết ---");
        mng.hienThi();
    }
}
