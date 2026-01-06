package GTS;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.sql.*;

public class XLTS implements IThisinh{
    Connection conn;
    ArrayList<Thisinh> dsTS;

    public XLTS() {
        dsTS = new ArrayList<>();
    }
    @Override
    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DLTS;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
//            JOptionPane.showMessageDialog(this, "Error" + e.getMessage());
//            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Thisinh> getTS() {
        try{
            String sql = "select * from tbThisinh";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            dsTS.clear();
            while (rs.next()){
                Thisinh ts = new Thisinh(
                        rs.getString("SoBD"),
                        rs.getString("Hoten"),
                        rs.getString("GT"),
                        rs.getString("NganhH"),
                        rs.getDouble("TongD")
                );
                dsTS.add(ts);
            }
            return dsTS;

        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    @Override
    public void deleteTS(String nganhhoc) {
        try {
            String sql = "delete from tbThisinh where NganhH = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nganhhoc);
            pstmt.executeUpdate();

        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
