package QLCB;

import javax.swing.*;
import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class QLCB implements ICanbo{
    Connection conn;
    ArrayList <Canbo> listcb;
    public QLCB(){
        listcb = new ArrayList();
    }

    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=QLCB;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("Kết nối thành công");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
        }
    }
    public void insertCB(Canbo cb){
        try {
            String sql = "insert into tbCanBo values (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, cb.getSotk());
            pstmt.setString(2, cb.getHoten());
            pstmt.setString(3, cb.getGT());
            pstmt.setString(4, cb.getDiachi());
            pstmt.setDouble(5, cb.getLuong());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @Override
    public ArrayList<Canbo> getCB() {
        try {
            String sql = "select * from tbCanBo";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            listcb.clear();
            while (rs.next()){
                Canbo cb = new Canbo(
                        rs.getString("SoTK"),
                        rs.getString("Hoten"),
                        rs.getString("GT"),
                        rs.getString("Diachi"),
                        rs.getDouble("Luong")
                );
                listcb.add(cb);
            }
            return listcb;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "title", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
