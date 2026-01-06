package GDiem;

import javax.swing.*;
import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class XLDiem {
    Connection conn;
    ArrayList <Hocvien> listHocvien;

    public XLDiem(){
        listHocvien = new ArrayList<>();
    }

    public void getCon(){
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DLDiem;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
        }
    }

    public ArrayList <Hocvien> getHV() {
        try {
            String sql = "select * from tbHocvien";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            listHocvien.clear();
            while (rs.next()){
                Hocvien h = new Hocvien(
                        rs.getString("MaHV"),
                        rs.getString("Hoten"),
                        rs.getString("Lop"),
                        rs.getDouble("Diem")
                );
                listHocvien.add(h);
            }
            return listHocvien;
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public void insertHV (Hocvien h) {
        try {
            String sql = "insert into tbHocvien values (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, h.getMaHV());
            pstmt.setString(2, h.getHoten());
            pstmt.setString(3, h.getLop());
            pstmt.setDouble(4, h.getDiem());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi1", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi1", JOptionPane.ERROR_MESSAGE);

        }
    }
}
