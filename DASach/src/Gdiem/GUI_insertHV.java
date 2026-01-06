package GSach;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI_insertHV extends JFrame implements ActionListener {
    JLabel lbMaHV, lbTen,lbDiem, lbLop;
    String[] nhaxb;
    JComboBox <String> cbLop;
    JTextField txtMaHV, txtHoten, txtDiem;
    JButton btnAdd;
    String[] datb;
    DefaultTableModel dtml;
    JTable tb;
    JScrollPane scp;
    XLSach xls;
    public GUI_insertHV(){

        xls = new XLSach();
        xls.getCon();

        lbLop = new JLabel("Lop:");
        lbLop.setBounds(20, 20, 100, 20);
        nhaxb = new String[]{"62th1", "G62pm1", "62pm2"};
        cbLop = new JComboBox<>(nhaxb);
        cbLop.setBounds(140, 20, 200, 20);

        lbMaHV = new JLabel("Ma HV:");
        lbMaHV.setBounds(370, 20, 100, 20);
        txtMaHV = new JTextField();
        txtMaHV.setBounds(480, 20, 100, 20);

        lbTen = new JLabel("Ten:");
        lbTen.setBounds(390, 40, 100, 20);
        txtHoten = new JTextField();
        txtHoten.setBounds(500, 30, 100, 20);

        lbDiem = new JLabel("Diem:");
        lbDiem.setBounds(410, 50, 100, 20);
        txtDiem = new JTextField();
        txtDiem.setBounds(520, 40, 100, 20);

        btnAdd = new JButton("Them");
        btnAdd.setBounds(600, 20, 70, 30);
        btnAdd.addActionListener(this);

        datb = new String[]{"Ma HV", "Tên ", "Diem", "Lop"};
        dtml = new DefaultTableModel(datb, 0);
        tb = new JTable(dtml);
        scp = new JScrollPane(tb);
        scp.setBounds(20, 110, 600, 600);

        setLayout(null);
        setVisible(true);
        setSize(700, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(lbLop);
        add(cbLop);
        add(lbTen);
        add(txtHoten);

        add(lbMaHV);
        add(txtMaHV);

        add(lbDiem);
        add(txtDiem);
        add(btnAdd);
        add(scp);

        loadData();
    }
    private void loadData(){
        dtml.setRowCount(0);
        ArrayList <Sach> list = xls.getSA();
        for(Sach s: list){
            Object[] row = new Object[]{
                    s.getMaS(),
                    s.getTenS(),
                    s.getNhaXB(),
                    s.getNamXB(),
                    s.getGiaB(),
                    s.getGiaB() * s.Khuyenmai()
            };
            dtml.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnAdd){
            dtml.setRowCount(0);
            //ArrayList <Sach> list = xls.getSAbyNXBGB(cbLop.getSelectedItem().toString(), Double.parseDouble(tfGiaB.getText()));
//            for(Sach s: list){
//                Object[] row = new Object[]{
//                        s.getMaS(),
//                        s.getTenS(),
//                        s.getNhaXB(),
//                        s.getNamXB(),
//                        s.getGiaB(),
//                        s.getGiaB() * s.Khuyenmai()
//                };
//                dtml.addRow(row);
//            }
            System.out.println("ok");
        }
    }
    public static void main(String[] args){
        new GUI_insertHV().setVisible(true);

    }


}
