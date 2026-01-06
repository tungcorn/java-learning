package GTS;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;

public class XLTS implements IThisinh{

    Connection conn;
    ArrayList <Thisinh> listTS;

    public XLTS() {
        listTS = new ArrayList<>();
    }

    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DLTS2;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
        }
    }

    public ArrayList<Thisinh> getTS() {
        try {
            String sql = "select * from tbThisinh";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            listTS.clear();
            while (rs.next()){
                Thisinh cb = new Thisinh(
                        rs.getString("SoBD"),
                        rs.getString("Hoten"),
                        rs.getString("GT"),
                        rs.getString("NganhH"),
                        rs.getDouble("TongD")
                );
                listTS.add(cb);
            }
            return listTS;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "title", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    @Override
    public void insertTS(Thisinh ts) {
        try {
            String sql = "insert into tbThisinh values (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, ts.getSoBD());
            pstmt.setString(2, ts.getHoten());
            pstmt.setString(3, ts.getGT());
            pstmt.setString(4, ts.getNganhH());
            pstmt.setDouble(5, ts.getTongD());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @Override
    public void xoaTS(String sobd) {
        try {
            String sql = "delete from tbThisinh where SoBD = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, sobd);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
        }
    }


}
