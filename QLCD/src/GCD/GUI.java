package GCD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI extends JFrame implements ActionListener {

    JLabel lbmaCD, lbtenCD, lbcasi, lbsobaihat, lbgiatien;
    JTextField tfmaCD, tftenCD, tfcasi, tfsobaihat, tfgiatien, tfTim;
    JButton btnClear, btnLuu, btnXoa, btnTim;
    String[] header;
    DefaultTableModel dtml;
    JTable tb;
    JScrollPane scp;
    XL xl;

    public GUI(){

        xl = new XL();
        xl.getCon();

        lbmaCD = new JLabel("Ma CD");
        lbmaCD.setBounds(20, 20, 100, 20);
        tfmaCD = new JTextField();
        tfmaCD.setBounds(130, 20, 150, 20);

        lbtenCD = new JLabel("Ten CD");
        lbtenCD.setBounds(20, 50, 100, 20);
        tftenCD = new JTextField();
        tftenCD.setBounds(130, 50, 150, 20);

        lbcasi = new JLabel("ca si");
        lbcasi.setBounds(20, 80, 100, 20);
        tfcasi = new JTextField();
        tfcasi.setBounds(130, 80, 150, 20);

        lbsobaihat = new JLabel("So bai hat");
        lbsobaihat.setBounds(300, 20, 100, 20);
        tfsobaihat = new JTextField();
        tfsobaihat.setBounds(410, 20, 150, 20);

        lbgiatien = new JLabel("Gia tien");
        lbgiatien.setBounds(300, 50, 100, 20);
        tfgiatien = new JTextField();
        tfgiatien.setBounds(410, 50, 150, 20);

        btnLuu = new JButton("Luu");
        btnLuu.setBounds(580, 20, 70, 30);
        btnLuu.addActionListener(this);

        btnClear = new JButton("Clear");
        btnClear.setBounds(580, 60, 70, 30);
        btnClear.addActionListener(this);

        btnXoa = new JButton("Xoa");
        btnXoa.setBounds(670, 20, 70, 30);
        btnXoa.addActionListener(this);

        btnTim = new JButton("Tim");
        btnTim.setBounds(670, 60, 70, 30);
        btnTim.addActionListener(this);

        header = new String[]{"Ma CD", "Ten CD", "Ca si", "So bai hat", "Gia tien"};
        dtml = new DefaultTableModel(header, 0);
        tb = new JTable(dtml);
        scp = new JScrollPane(tb);
        scp.setBounds(20, 200, 700, 700);

        addComponents(lbmaCD, lbtenCD, lbcasi, lbsobaihat, lbgiatien, tfmaCD, tftenCD, tfcasi, tfsobaihat, tfgiatien, btnLuu, btnClear, btnTim, btnXoa, scp);

        setLayout(null);
        setVisible(true);
        setSize(1000, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadData(xl.printCD());

    }

    private void addComponents(JComponent... components){
        for (JComponent component : components){
            add(component);
        }
    }

    public void loadData(ArrayList <CD> list){
        dtml.setRowCount(0);
        ArrayList <CD> listCD = list;
        for (CD cd : listCD){
            Object[] row = new Object[]{
                    cd.getMaCD(),
                    cd.getTenCD(),
                    cd.getCasi(),
                    cd.getSobaihat(),
                    cd.getGiatien()
            };
            dtml.addRow(row);
        }
    }
    public void clearData(){
        tfmaCD.setText("");
        tftenCD.setText("");
        tfcasi.setText("");
        tfsobaihat.setText("");
        tfgiatien.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnLuu){
            CD cd = new CD(tfmaCD.getText().toString(), tftenCD.getText().toString(), tfcasi.getText().toString(), Integer.parseInt(tfsobaihat.getText().toString()), Double.parseDouble(tfgiatien.getText().toString()));
            xl.addCD(cd);
            loadData(xl.printCD());
        }
        if (e.getSource() == btnClear){
            clearData();
        }
        if (e.getSource() == btnXoa){
            JOptionPane.showInputDialog(this, "Ma CD", "Ma CD", JOptionPane.INFORMATION_MESSAGE);
        }
        if (e.getSource() == btnTim){
            String macd = JOptionPane.showInputDialog(this, "Ten CD", "Ten CD", JOptionPane.INFORMATION_MESSAGE );
            dtml.setRowCount(0);
//            ArrayList <CD> listCD = xl.TimCD(macd);
//            for (CD cd : listCD){
//                Object[] row = new Object[]{
//                        cd.getMaCD(),
//                        cd.getTenCD(),
//                        cd.getCasi(),
//                        cd.getSobaihat(),
//                        cd.getGiatien()
//                };
//                dtml.addRow(row);
//            }
            loadData(xl.TimCD(macd));

        }
    }
    public static void main(String[] args){
        new GUI();
    }
}
