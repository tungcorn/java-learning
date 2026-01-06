import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

class DemoSwing extends JFrame implements ActionListener {
    JLabel lbSoTK, lbHoTen, lbGT, lbDiachi, lbSodu;
    JTextField SoTK, HoTen, GT, Sodu;
    JComboBox<String> Diachi;
    String[] diachi;
    JButton btnThem, btnTest;
    String[] tbKhachhang;
    DefaultTableModel dtm;
    JTable tb;
    JScrollPane sp;
    Connection conn;

//    class DemoEvent implements ActionListener {
//        DemoSwing dsg;
//        public DemoEvent(DemoSwing dsg) {
//            this.dsg = dsg;
//
//        }
//        public void actionPerformed(ActionEvent e) {
//            Object obj = e.getSource();
//            if (obj instanceof JButton) {
//                JButton jbtn = (JButton) obj;
//                System.out.println("Ban vua click " + jbtn.getText());
//                dsg.SoTK.setText(jbtn.getText());
//            }
//        }
//    }

        public DemoSwing() {

            connectDatabase();
            lbSoTK = new JLabel("Số Tài Khoản:");
            lbSoTK.setBounds(20, 20, 100, 50);
            SoTK = new JTextField();
            SoTK.setBounds(130, 20, 100, 50);

            lbHoTen = new JLabel("Họ tên:");
            lbHoTen.setBounds(20, 80, 50, 50);
            HoTen = new JTextField();
            HoTen.setBounds(80, 80, 100, 50);

            lbGT = new JLabel("Giới tính:");
            lbGT.setBounds(20, 140, 50, 50);
            GT = new JTextField();
            GT.setBounds(80, 140, 100, 50);

            lbSodu = new JLabel("Số Dư Tài Khoản:");
            lbSodu.setBounds(450, 20, 100, 50);
            Sodu = new JTextField();
            Sodu.setBounds(560, 20, 100, 50);

            lbDiachi = new JLabel("Địa chỉ:");
            lbDiachi.setBounds(450, 80, 100, 50);
            diachi = new String[]{"Hà Nội", "Hải Phòng", "Thanh Hóa"};
            Diachi = new JComboBox<>(diachi);
            Diachi.setBounds(560, 80, 100, 50);

            btnThem = new JButton("Add");
            btnThem.setBounds(750, 50, 100, 100);
            btnThem.addActionListener(this);

//            DemoEvent de = new DemoEvent(this);

            btnTest = new JButton("Click");
            btnTest.setBackground(Color.orange);
            btnTest.setBounds(900, 100, 100, 100);
//            btnTest.addActionListener(de);
            btnTest.addActionListener(this);

            JButton btn2 = new JButton("Click 2");
            btn2.setBackground(Color.cyan);
            btn2.setBounds(900, 300, 100, 100);
//            btn2.addActionListener(de);
            btn2.addActionListener(this);

            JButton btn3 = new JButton("Click 3");
            btn3.setBackground(Color.pink);
            btn3.setBounds(900, 200, 100, 100);
            btn3.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    super.mouseClicked(e);
                }
            });


            tbKhachhang = new String[]{"SoTK", "Hoten", "GT", "Diachi", "Sodu"};
            dtm = new DefaultTableModel(tbKhachhang, 0);
            tb = new JTable(dtm);
            sp = new JScrollPane(tb);
            sp.setBounds(20, 250, 900, 400);
            if(conn != null){
                loadData();
            }

            add(lbSoTK);
            add(SoTK);
            add(lbHoTen);
            add(HoTen);
            add(lbGT);
            add(GT);
            add(lbDiachi);
            add(Diachi);
            add(lbSodu);
            add(Sodu);
            add(sp);
            add(btnThem);
//            add(btnTest);
//            add(btn2);

            setLayout(null);
            setSize(1000, 600);
            setVisible(true);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setResizable(true);
        }


    private void connectDatabase() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=NganHang;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
//            JOptionPane.showMessageDialog(this, "Error" + e.getMessage());
//            e.printStackTrace();
        }
    }
    private void loadData() {
            try{
                dtm.setRowCount(0);

                String query = "SELECT * FROM KhachHang";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);

                while (rs.next()){
                    Object[] row = {
                            rs.getString("SoTK"),
                            rs.getString("HoTen"),
                            rs.getString("GioiTinh"),
                            rs.getString("DiaChi"),
                            rs.getString("SoDu")

                    };
                    dtm.addRow(row);
                }
                stmt.close();
                rs.close();

            } catch (SQLException e){
                System.out.println(e.getMessage());
            }
    }
    private void insertData(){
            try{
                String query = "insert into KhachHang (SoTK, HoTen, GioiTinh, DiaChi, SoDu) values (?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(query);

                pstmt.setString(1, SoTK.getText().trim());
                pstmt.setString(2, HoTen.getText().trim());
                pstmt.setString(3, GT.getText().trim());
                pstmt.setString(4, (String) Diachi.getSelectedItem());
                pstmt.setDouble(5, Double.parseDouble(Sodu.getText().trim()));

                int result = pstmt.executeUpdate();

                if(result > 0){
                    System.out.println("Them thanh cong");
                    clearData();
                    loadData();
                }

                pstmt.close();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e){
                JOptionPane.showMessageDialog(this, "khong hop le", "loi nhap lieu", JOptionPane.WARNING_MESSAGE);
            }
    }
    private void clearData(){
            SoTK.setText("");
            HoTen.setText("");
            GT.setText("");
            Sodu.setText("");
            Diachi.setSelectedIndex(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource() == btnThem){
                insertData();
            }
            else System.out.println("Ban vua click " + e.getActionCommand());

    }


}

public class GUI_insertKH {
    public static void main(String[] args) {
        new DemoSwing();

    }
}

