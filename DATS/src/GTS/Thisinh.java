package GTS;

public class Thisinh {
    String SoBD;
    String Hoten;
    String GT;
    String NganhH;
    Double TongD;

    public Thisinh() {
    }

    public Thisinh(String soBD, String hoten, String GT, String nganhH, Double tongD) {
        SoBD = soBD;
        Hoten = hoten;
        this.GT = GT;
        NganhH = nganhH;
        TongD = tongD;
    }

    public void setSoBD(String soBD) {
        SoBD = soBD;
    }

    public void setHoten(String hoten) {
        Hoten = hoten;
    }

    public void setGT(String GT) {
        this.GT = GT;
    }

    public void setNganhH(String nganhH) {
        NganhH = nganhH;
    }

    public void setTongD(Double tongD) {
        TongD = tongD;
    }

    public String getSoBD() {
        return SoBD;
    }

    public String getHoten() {
        return Hoten;
    }

    public String getGT() {
        return GT;
    }

    public String getNganhH() {
        return NganhH;
    }

    public Double getTongD() {
        return TongD;
    }
    public void Xettuyen() {
        if(this.getTongD() > 20) System.out.println("Trúng tuyển");
        else System.out.println("Không trúng tuyển");
    }

    public static void main(String[] args) {



    }
}
