package B3_SS9;

public class Manager extends Employee{
    private String phongBan;

    public Manager(String ten, double luongCoBan, String phongBan) {
        super(ten, luongCoBan);

        this.phongBan = phongBan;
        System.out.println("-> Đã gọi Constructor của Manager");
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Phòng ban: " + phongBan);
    }
}
