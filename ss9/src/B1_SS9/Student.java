package B1_SS9;

public class Student extends Person {
    private String maSV;
    private double diemTB;

    public Student(String hoTen, int tuoi, String maSV, double diemTB) {
        super(hoTen, tuoi);
        this.maSV = maSV;
        this.diemTB = diemTB;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Mã sinh viên: " + maSV);
        System.out.println("Điểm trung bình: " + diemTB);
    }
}
