package GLuong;

public class Nhanvien extends Person{
    String Diachi;
    double Luong;

    public Nhanvien(String maNV, String hoten, String diachi, double luong) {
        super(maNV, hoten);
        Diachi = diachi;
        Luong = luong;
    }

    public Nhanvien() {
        super();
    }

    public String getDiachi() {
        return Diachi;
    }

    public void setDiachi(String diachi) {
        Diachi = diachi;
    }

    public double getLuong() {
        return Luong;
    }

    public void setLuong(double luong) {
        Luong = luong;
    }
}
