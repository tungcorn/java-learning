package GTS;

public class Thisinh {
    String SoBD;
    String Hoten;
    String GT;
    String NganhH;
    double TongD;

    public Thisinh() {
    }

    public String getSoBD() {
        return SoBD;
    }

    public void setSoBD(String soBD) {
        SoBD = soBD;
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

    public String getNganhH() {
        return NganhH;
    }

    public void setNganhH(String nganhH) {
        NganhH = nganhH;
    }

    public double getTongD() {
        return TongD;
    }

    public void setTongD(double tongD) {
        TongD = tongD;
    }

    public Thisinh(String soBD, String hoten, String GT, String nganhH, double tongD) {
        SoBD = soBD;
        Hoten = hoten;
        this.GT = GT;
        NganhH = nganhH;
        TongD = tongD;
    }
    public String Hocbong(){
        if(TongD >= 29) return "HB";
        return null;
    }
}
