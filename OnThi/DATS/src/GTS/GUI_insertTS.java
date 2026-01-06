package GTS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUI_insertTS extends JFrame implements ActionListener {

    JLabel lbSobd, lbHoten, lbGT, lbNganhh, lbTongd;
    JTextField tfSobd, tfHoten, tfTongd;
    JComboBox <String> cbNganhh;
    String[] nganhh;
    JRadioButton rbGTNam, rbGTNu;
    DefaultTableModel dtml;
    JTable tb;
    String[] header;
    JScrollPane scp;
    JButton btnThem, btnXoa;
    XLTS xlts;
    public GUI_insertTS() {
        xlts = new XLTS();
        xlts.getCon();

        lbSobd = new JLabel("So BD");
        lbSobd.setBounds(20, 20, 80, 20);
        tfSobd = new JTextField();
        tfSobd.setBounds(110, 20, 150, 20);

        lbHoten = new JLabel("Ho ten");
        lbHoten.setBounds(20, 60, 80, 20);
        tfHoten = new JTextField();
        tfHoten.setBounds(110, 60, 150, 20);

        lbTongd = new JLabel("Tong diem");
        lbTongd.setBounds(20, 100, 80, 20);
        tfTongd = new JTextField();
        tfTongd.setBounds(110, 100, 150, 20);

        lbGT = new JLabel("Gioi tinh");
        lbGT.setBounds(300, 20, 80, 20);
        rbGTNam = new JRadioButton("Nam");
        rbGTNam.setBounds(390, 20, 80, 20);
        rbGTNam.setSelected(true);

        rbGTNu = new JRadioButton("Nữ");
        rbGTNu.setBounds(480, 20, 80, 20);


        lbNganhh = new JLabel("Nganh hoc");
        lbNganhh.setBounds(300, 60, 80, 20);
        nganhh = new String[]{"Trí tuệ nhân tạo", "Cơ khí", "Công trình thủy"};
        cbNganhh = new JComboBox<>(nganhh);
        cbNganhh.setBounds(390, 60, 150, 20);

        btnThem = new JButton("Thêm thí sinh mới");
        btnThem.setBounds(600, 30, 120, 40);
        btnThem.addActionListener(this);

        btnXoa = new JButton("Xoa");
        btnXoa.setBounds(600, 80, 120, 40);
        btnXoa.addActionListener(this);

        header = new String[]{"So bao danh", " Ho ten", "Gioi tinh", "Nganh hoc", "Tong diem", "Hoc bong"};
        dtml = new DefaultTableModel(header, 0);
        tb = new JTable(dtml);
        scp = new JScrollPane(tb);
        scp.setBounds(20, 150, 700, 700);

        setLayout(null);
        setVisible(true);
        setSize(1100, 1100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        addComponents(lbGT, lbNganhh, lbTongd, lbHoten, lbSobd, tfHoten, tfTongd, tfSobd, cbNganhh, rbGTNam, rbGTNu, scp, btnThem, btnXoa);

        loadData();
    }
    private void addComponents(JComponent... components){
        for (JComponent component : components){
            add(component);
        }
    }
    public void loadData(){
        dtml.setRowCount(0);
        ArrayList<Thisinh> listts = xlts.getTS();
        for (Thisinh ts : listts) {
            Object[] row = new Object[]{
                    ts.getSoBD(),
                    ts.getHoten(),
                    ts.getGT(),
                    ts.getNganhH(),
                    ts.getTongD(),
                    ts.Hocbong()
            };
            dtml.addRow(row);
        }
    }
    public static void main(String[] args) {
        new GUI_insertTS();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnThem){
            Thisinh ts = new Thisinh(
                    tfSobd.getText().trim(),
                    tfHoten.getText().trim(),
                    rbGTNam.isSelected() ? "Nam" : "Nữ",
                    (String) cbNganhh.getSelectedItem(),
                    Double.parseDouble(tfTongd.getText())
            );
            xlts.insertTS(ts);
            loadData();
        }
        if(e.getSource() == btnXoa){
            String sobd = JOptionPane.showInputDialog(this, "So bao danh", "So bao danh", JOptionPane.QUESTION_MESSAGE);
            int cf = JOptionPane.showConfirmDialog(this, "", "Xac nhan", JOptionPane.YES_NO_OPTION);
            if(cf == JOptionPane.YES_OPTION){
                xlts.xoaTS(sobd);
                loadData();
            }
        }
    }
}

