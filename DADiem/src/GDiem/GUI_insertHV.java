package GDiem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI_insertHV extends JFrame implements ActionListener {

    SpinnerDateModel sdm1;
    JLabel lbMaHV, lbHoten, lbLop, lbDiem, lbNgay;
    JTextField tfMaHV, tfHoten, tfDiem;
    JComboBox <String> cbLop;
    String[] lop;
    JButton btnInsert;
    String[] header;
    DefaultTableModel dtml;
    JTable tb;
    JScrollPane scp;
    XLDiem xlDiem;

    public GUI_insertHV() {

        xlDiem = new XLDiem();
        xlDiem.getCon();

        lbMaHV = new JLabel("MaHV");
        lbMaHV.setBounds(20, 20, 100, 20);
        tfMaHV = new JTextField();
        tfMaHV.setBounds(130, 20, 200, 20);

        lbHoten = new JLabel("Hoten");
        lbHoten.setBounds(20, 50, 100, 20);
        tfHoten = new JTextField();
        tfHoten.setBounds(130, 50, 200, 20);

        lbNgay = new JLabel("Ngay");
        lbNgay.setBounds(20, 80, 100, 20);
        sdm1 = new SpinnerDateModel();
        JSpinner spngay = new JSpinner(sdm1);
        spngay.setBounds(130, 80, 200, 20);
        JSpinner.DateEditor de = new JSpinner.DateEditor(spngay, "yyyy/MM/dd");
        spngay.setEditor(de);

        lbLop = new JLabel("Lop");
        lbLop.setBounds(360, 20, 100, 20);
        lop = new String[]{"62H1", "62PM1", "62PM2"};
        cbLop = new JComboBox<>(lop);
        cbLop.setBounds(470, 20, 200, 20);

        lbDiem = new JLabel("Diem");
        lbDiem.setBounds(360, 50, 100, 20);
        tfDiem = new JTextField();
        tfDiem.setBounds(470, 50, 200, 20);

        btnInsert = new JButton("Insert");
        btnInsert.setBounds(700, 30, 80, 40);
        btnInsert.addActionListener(this);

        header = new String[]{"MaHV", "Hoten", "Lop", "Diem", "Ketqua"};
        dtml = new DefaultTableModel(header, 0);
        tb = new JTable(dtml);
        scp = new JScrollPane(tb);
        scp.setBounds(20, 100, 700, 700);

        setLayout(null);
        setVisible(true);
        setSize(1000, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        addComponents(lbMaHV, lbHoten, lbLop, lbDiem, tfMaHV, tfHoten, tfDiem, cbLop, btnInsert, scp, lbNgay, spngay);

        loadData();
    }
    private void addComponents(JComponent... components){
        for (JComponent component : components){
            add(component);
        }
    }

    private void loadData(){
        dtml.setRowCount(0);
        ArrayList <Hocvien> list = xlDiem.getHV();
        for (Hocvien hv : list){
            Object[] row = new Object[]{
                    hv.getMaHV(),
                    hv.getHoten(),
                    hv.getLop(),
                    hv.getDiem(),
                    hv.Ketqua()
            };
            dtml.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnInsert){
            Hocvien h = new Hocvien(tfMaHV.getText().toString(), tfHoten.getText().toString(), cbLop.getSelectedItem().toString(), Double.parseDouble(tfDiem.getText()));
            xlDiem.insertHV(h);
            loadData();
        }
    }
    public static void main(String[] args){
        new GUI_insertHV();
    }
}
