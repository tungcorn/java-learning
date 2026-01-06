package GSach;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI_findSA extends JFrame implements ActionListener {
    JLabel lbNhaXB, lbGiaB;
    String[] nhaxb;
    JComboBox <String> cbNhaXB;
    JTextField tfGiaB;
    JButton btnTim;
    String[] datb;
    DefaultTableModel dtml;
    JTable tb;
    JScrollPane scp;
    XLSach xls;
    public GUI_findSA(){

        xls = new XLSach();
        xls.getCon();

        lbNhaXB = new JLabel("NhaXB:");
        lbNhaXB.setBounds(20, 20, 100, 20);
        nhaxb = new String[]{"Kim Đồng", "Giáo dục", "Thanh niên"};
        cbNhaXB = new JComboBox<>(nhaxb);
        cbNhaXB.setBounds(140, 20, 200, 20);

        lbGiaB = new JLabel("GiaB:");
        lbGiaB.setBounds(370, 20, 100, 20);
        tfGiaB = new JTextField();
        tfGiaB.setBounds(480, 20, 100, 20);

        btnTim = new JButton("Tim");
        btnTim.setBounds(600, 20, 70, 30);
        btnTim.addActionListener(this);

        datb = new String[]{"Mã sách", "Tên sách", "Nhà xuất bản", "Năm xuất bản", "Giá bán", "Khuyến mại"};
        dtml = new DefaultTableModel(datb, 0);
        tb = new JTable(dtml);
        scp = new JScrollPane(tb);
        scp.setBounds(20, 110, 600, 600);

        setLayout(null);
        setVisible(true);
        setSize(700, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(lbGiaB);
        add(tfGiaB);
        add(lbNhaXB);
        add(cbNhaXB);
        add(btnTim);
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
        if(e.getSource() == btnTim){
            dtml.setRowCount(0);
            ArrayList <Sach> list = xls.getSAbyNXBGB(cbNhaXB.getSelectedItem().toString(), Double.parseDouble(tfGiaB.getText()));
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
    }
    public static void main(String[] args){
        new GUI_findSA();

    }


}
