package GDiem;

public class Hocvien {
    private String MaHV;
    private String Hoten;
    private String Lop;
    private double Diem;

    public Hocvien() {
    }

    public Hocvien(String maHV, String hoten, String lop, double diem) {
        MaHV = maHV;
        Hoten = hoten;
        Lop = lop;
        Diem = diem;
    }

    public String getMaHV() {
        return MaHV;
    }

    public void setMaHV(String maHV) {
        MaHV = maHV;
    }

    public String getHoten() {
        return Hoten;
    }

    public void setHoten(String hoten) {
        Hoten = hoten;
    }

    public String getLop() {
        return Lop;
    }

    public void setLop(String lop) {
        Lop = lop;
    }

    public double getDiem() {
        return Diem;
    }

    public void setDiem(double diem) {
        Diem = diem;
    }
    public String Ketqua(){
        if(this.getDiem() >= 25) return "Do";
        return "";
    }
}
