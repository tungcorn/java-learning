package GLuong;

import javax.swing.*;
import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;

public class XLLuong {
    Connection conn;
//    ArrayList <Nhanvien> listnv;

    public XLLuong(){
//        listnv = new ArrayList<>();
    }

    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DLLuong;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
        }
    }

    public Nhanvien getNVbyMa(String manv){
        try {
            String sql = "select * from tbNhanvien where MaNV = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, manv);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                Nhanvien nv = new Nhanvien(
                        rs.getString("MaNV"),
                        rs.getString("Hoten"),
                        rs.getString("Diachi"),
                        rs.getDouble("Luong")
                );
                return nv;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi tim", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }
    public void updateNV (Nhanvien nv) {
        try {
            String sql = "update tbNhanvien set Hoten = ?, Diachi = ?, Luong = ? where MaNV = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nv.getHoten());
            pstmt.setString(2, nv.getDiachi());
            pstmt.setDouble(3, nv.getLuong());
            pstmt.setString(4, nv.getMaNV());
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "thanh cong", null, JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi update", JOptionPane.ERROR_MESSAGE);
        }

    }
}
