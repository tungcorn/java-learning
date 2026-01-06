package GLuong;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.classfile.Label;

public class GUI_updateNV extends JFrame implements ActionListener {
    JLabel lbMaNV, lbHoten, lbDiachi, lbLuong;
    JTextField tfMaNV, tfHoten, tfLuong;
    JComboBox <String> cbDiachi;
    String[] diachi;
    JButton btnTim, btnUpdate;
    XLLuong xlluong;
    public GUI_updateNV() {

        xlluong = new XLLuong();
        xlluong.getCon();

        lbMaNV = new JLabel("Ma NV");
        lbMaNV.setBounds(20, 20, 100, 20);
        tfMaNV = new JTextField();
        tfMaNV.setBounds(130, 20, 250, 20);

        lbHoten = new JLabel("Ho ten");
        lbHoten.setBounds(20, 60, 100, 20);
        tfHoten = new JTextField();
        tfHoten.setBounds(130, 60, 250, 20);

        lbLuong = new JLabel("Luong");
        lbLuong.setBounds(20, 100, 100, 20);
        tfLuong = new JTextField();
        tfLuong.setBounds(130, 100, 250, 20);

        lbDiachi = new JLabel("Dia chi");
        lbDiachi.setBounds(400, 20, 100, 20);
        diachi = new String[]{"Hải Phòng", "Hà Nội", "Nam Định"};
        cbDiachi = new JComboBox<>(diachi);
        cbDiachi.setBounds(510, 20, 250, 20);
        cbDiachi.setEditable(true);

        btnTim = new JButton("Tìm kiếm nhân viên");
        btnTim.setBounds(800, 20, 100, 30);
        btnTim.addActionListener(this);

        btnUpdate = new JButton("Cập nhật nhân viên");
        btnUpdate.setBounds(800, 60, 100, 30);
        btnUpdate.addActionListener(this);

        addComponents(lbMaNV, lbHoten, lbDiachi, lbLuong, tfHoten, tfMaNV, tfLuong, cbDiachi, btnTim, btnUpdate);

        setLayout(null);
        setVisible(true);
        setSize(1100, 1100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    private void addComponents(JComponent... components){
        for (JComponent component : components){
            add(component);
        }
    }
    public static void main(String[] args){
        new GUI_updateNV();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnTim){
            Nhanvien nv = xlluong.getNVbyMa(tfMaNV.getText().trim());
            if(nv != null){
                tfHoten.setText(nv.getHoten());
                tfLuong.setText(Double.toString((nv.getLuong())));
                cbDiachi.setSelectedItem(nv.getDiachi());
            }
        }
        if(e.getSource() == btnUpdate){
            Nhanvien nv = new Nhanvien(tfMaNV.getText(), tfHoten.getText(), cbDiachi.getSelectedItem().toString(), Double.parseDouble(tfLuong.getText()));
            if(nv != null){
                xlluong.updateNV(nv);
            }
        }
    }
}
