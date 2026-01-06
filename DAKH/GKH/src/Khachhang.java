public class Khachhang extends Person {
    String Diachi;
    Double Sodu;

    public Khachhang() {
        super();
    }

    public Khachhang(String SoTK, String Hoten, String GT, String Diachi, Double Sodu) {
        super(SoTK, Hoten, GT);
        this.Diachi = Diachi;
        this.Sodu = Sodu;
    }

    public String getDiachi() {
        return Diachi;
    }

    public Double getSodu() {
        return Sodu;
    }

    public void setDiachi(String diachi) {
        Diachi = diachi;
    }

    public void setSodu(Double sodu) {
        Sodu = sodu;
    }
    public void Khuyenmai(){
        if(this.getGT().equals("Nu")) System.out.println("Khuyen mai");
    }
}
