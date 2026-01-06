package QLCB;

public class Canbo {
    private String Sotk;
    private String Hoten;
    private String GT;
    private String Diachi;
    private double Luong;

    public Canbo(String sotk, String hoten, String GT, String diachi, double luong) {
        Sotk = sotk;
        Hoten = hoten;
        this.GT = GT;
        Diachi = diachi;
        Luong = luong;
    }

    public Canbo() {
    }

    public String getSotk() {
        return Sotk;
    }

    public void setSotk(String sotk) {
        Sotk = sotk;
    }

    public String getHoten() {
        return Hoten;
    }

    public void setHoten(String hoten) {
        Hoten = hoten;
    }

    public String getGT() {
        return GT;
    }

    public void setGT(String GT) {
        this.GT = GT;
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
