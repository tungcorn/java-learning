abstract public class Person {
    private String SoTK;
    private String Hoten;
    private String GT;

    public Person(){}
    public Person(String SoTK, String Hoten, String GT) {
        this.SoTK = SoTK;
        this.Hoten = Hoten;
        this.GT = GT;
    }

    public String getsoTK() {
        return SoTK;
    }

    public String gethoTen() {
        return Hoten;
    }

    public String getGT() {
        return GT;
    }

    public void setSoTK(String soTK) {
        this.SoTK = soTK;
    }

    public void setHoTen(String Hoten) {
        this.Hoten = Hoten;
    }

    public void setGT(String GT) {
        this.GT = GT;
    }
    abstract public void Khuyenmai ();
}
