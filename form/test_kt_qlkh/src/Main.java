import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class DemoSwing extends JFrame {
    String[] tbKhachhang;
    DefaultTableModel dtm;
    JTable tb;
    JScrollPane sp;
    public DemoSwing(){
        tbKhachhang = new String[] {"SoTK", "Hoten", "GT", "Diachi", "Sodu"};
        dtm = new DefaultTableModel(tbKhachhang, 0);
        tb = new JTable(dtm);
        sp = new JScrollPane(tb);


    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        new DemoSwing();

    }
}