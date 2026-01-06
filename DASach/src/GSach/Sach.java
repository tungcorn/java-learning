package GSach;

public class Sach {
    String MaS;
    String TenS;
    String NhaXB;
    int NamXB;
    double GiaB;

    public Sach() {
    }

    public Sach(String maS, String tenS, String nhaXB, int namXB, double giaB) {
        MaS = maS;
        TenS = tenS;
        NhaXB = nhaXB;
        NamXB = namXB;
        GiaB = giaB;
    }

    public String getMaS() {
        return MaS;
    }

    public void setMaS(String maS) {
        MaS = maS;
    }

    public String getTenS() {
        return TenS;
    }

    public void setTenS(String tenS) {
        TenS = tenS;
    }

    public String getNhaXB() {
        return NhaXB;
    }

    public void setNhaXB(String nhaXB) {
        NhaXB = nhaXB;
    }

    public int getNamXB() {
        return NamXB;
    }

    public void setNamXB(int namXB) {
        NamXB = namXB;
    }

    public double getGiaB() {
        return GiaB;
    }

    public void setGiaB(double giaB) {
        GiaB = giaB;
    }
    public double Khuyenmai(){
        if(this.getNamXB() < 2019) return 0.75;
        return 1;
    }
}
