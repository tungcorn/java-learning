package GCD;

public class CD {
    String maCD;
    String tenCD;
    String casi;
    int sobaihat;
    Double giatien;

    public CD(String maCD, String tenCD, String casi, int sobaihat, Double giatien) {
        this.maCD = maCD;
        this.tenCD = tenCD;
        this.casi = casi;
        this.sobaihat = sobaihat;
        this.giatien = giatien;
    }

    public CD() {
    }

    public String getMaCD() {
        return maCD;
    }

    public void setMaCD(String maCD) {
        this.maCD = maCD;
    }

    public String getTenCD() {
        return tenCD;
    }

    public void setTenCD(String tenCD) {
        this.tenCD = tenCD;
    }

    public String getCasi() {
        return casi;
    }

    public void setCasi(String casi) {
        this.casi = casi;
    }

    public int getSobaihat() {
        return sobaihat;
    }

    public void setSobaihat(int sobaihat) {
        this.sobaihat = sobaihat;
    }

    public Double getGiatien() {
        return giatien;
    }

    public void setGiatien(Double giatien) {
        this.giatien = giatien;
    }
}
