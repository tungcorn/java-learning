package QLCB;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GuiInsertCB extends JFrame implements ActionListener {

    JLabel lbSotk, lbHoten, lbGT, lbDiachi, lbLuong;
    JTextField tfSotk, tfHoten, tfGT, tfDiachi, tfLuong;
    JButton btnSave;
    DefaultTableModel dtml;
    String[] header;
    JTable tb;
    JScrollPane jsp;
    QLCB qlcb;

    public GuiInsertCB(){
        qlcb = new QLCB();
        qlcb.getCon();

        lbSotk = new JLabel("So tk");
        lbSotk.setBounds(20, 20, 80, 20);
        tfSotk = new JTextField();
        tfSotk.setBounds(110, 20, 150, 20);

        lbHoten = new JLabel("Ho ten");
        lbHoten.setBounds(20, 60, 80, 20);
        tfHoten = new JTextField();
        tfHoten.setBounds(110, 60, 150, 20);

        lbGT = new JLabel("Gioi tinh");
        lbGT.setBounds(20, 100, 80, 20);
        tfGT = new JTextField();
        tfGT.setBounds(110, 100, 150, 20);

        lbDiachi = new JLabel("Dia chi");
        lbDiachi.setBounds(300, 20, 80, 20);
        tfDiachi = new JTextField();
        tfDiachi.setBounds(390, 20, 150, 20);

        lbLuong = new JLabel("Luong");
        lbLuong.setBounds(300, 60, 80, 20);
        tfLuong = new JTextField();
        tfLuong.setBounds(390, 60, 150, 20);

        btnSave = new JButton("Save");
        btnSave.setBounds(600, 30, 100, 40);
        btnSave.addActionListener(this);

        header = new String[]{"So tk", "Ho ten",  "Gioi tinh", "Dia chi", "Luong"};
        dtml = new DefaultTableModel(header, 0);
        tb = new JTable(dtml);
        jsp = new JScrollPane(tb);
        jsp.setBounds(20, 150, 700, 700);

        setLayout(null);
        setVisible(true);
        setSize(1100, 1100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        addComponents(lbSotk, lbHoten, lbGT, lbDiachi, lbLuong, tfSotk, tfDiachi, tfLuong, tfGT, tfHoten, btnSave, jsp);

        loadData();
    }
    private void addComponents(JComponent... components){
        for (JComponent component : components){
            add(component);
        }
    }
    public void loadData(){
        dtml.setRowCount(0);
        ArrayList <Canbo> listcb = qlcb.getCB();
        for (Canbo cb : listcb) {
            Object[] row = new Object[]{
                    cb.getSotk(),
                    cb.getHoten(),
                    cb.getGT(),
                    cb.getDiachi(),
                    cb.getLuong()
            };
            dtml.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnSave) {
            Canbo cb = new Canbo(tfSotk.getText().trim(), tfHoten.getText().trim(), tfGT.getText().trim(), tfDiachi.getText().trim(), Double.parseDouble((tfLuong.getText())));
            Test_insertCB.doInsertCB(cb);
            loadData();
        }
    }

    public static void main (String[] args) {
        new GuiInsertCB();
    }
}
