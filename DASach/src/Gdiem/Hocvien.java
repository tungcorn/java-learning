package Gdiem;

public class Hocvien {
    private String MaHV;
    private String Hoten;
    private String Lop;
    private double Diem;

    public String Ketqua () {
        return (Diem >= 25) ? "Dat" : "null";
    }

    public Hocvien(String maHV, String hoten, String lop, double diem) {
        MaHV = maHV;
        Hoten = hoten;
        Lop = lop;
        Diem = diem;
    }

    public Hocvien(){}

    public String getMaHV() {
        return MaHV;
    }

    public String getHoten() {
        return Hoten;
    }

    public String getLop() {
        return Lop;
    }

    public double getDiem() {
        return Diem;
    }

    public void setMaHV(String maHV) {
        MaHV = maHV;
    }

    public void setHoten(String hoten) {
        Hoten = hoten;
    }

    public void setLop(String lop) {
        Lop = lop;
    }

    public void setDiem(double diem) {
        Diem = diem;
    }
}
