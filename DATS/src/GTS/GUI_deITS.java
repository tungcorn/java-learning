package GTS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI_deITS extends JFrame implements ActionListener{
    JLabel lbNganh;
    JComboBox <String> cbNganh;
    String[] nganhhoc, header;
    JButton btnXoa;
    JTable tb;
    DefaultTableModel dtml;
    JScrollPane jsp;
    XLTS xlts;
    public GUI_deITS(){

        XLTS

        xlts = new XLTS();
        xlts.getCon();

        lbNganh = new JLabel("Nganh");
        lbNganh.setBounds(20, 20, 100, 30);
        nganhhoc = new String[]{"Hệ thống thông tin", "Kỹ thuật ô tô", "Công trình biển"};
        cbNganh = new JComboBox<>(nganhhoc);
        cbNganh.setBounds(130, 20, 200, 30);

        btnXoa = new JButton("Delete");
        btnXoa.setBounds(360, 20, 70, 30);
        btnXoa.addActionListener(this);

        header = new String[]{"SoBD", "Hoten", "GT", "NganhH", "TongD"};
        dtml = new DefaultTableModel(header, 0);
        tb = new JTable(dtml);
        jsp = new JScrollPane(tb);
        jsp.setBounds(20, 140, 500, 600);

        setLayout(null);
        setSize(700, 700);
        setVisible(true);
//        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(lbNganh);
        add(cbNganh);
        add(btnXoa);
        add(jsp);

        loadData();
    }
    private void loadData(){
        dtml.setRowCount(0);
        ArrayList <Thisinh> list = xlts.getTS();
        for(Thisinh ts : list){
            Object[] row = new Object[]{
                    ts.getSoBD(),
                    ts.getHoten(),
                    ts.getGT(),
                    ts.getNganhH(),
                    ts.getTongD()
            };
            dtml.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnXoa){
            String nganhhoc = (String) cbNganh.getSelectedItem();

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Xoa thi sinh nganh " + nganhhoc,
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION){
                xlts.deleteTS(nganhhoc);
                loadData();
            }
        }
    }
    public static void main(String[] args){


        new GUI_deITS();
    }
}
