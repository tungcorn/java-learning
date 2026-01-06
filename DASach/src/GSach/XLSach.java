package GSach;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;

public class XLSach implements ISach{
    Connection conn = null;
    ArrayList <Sach> tbSach;

    public XLSach(){
        tbSach = new ArrayList<>();
    }

    @Override
    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DLSach;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("thanh cong");
        } catch (SQLException e){
            System.out.println("ngu");
        }
    }

    @Override
    public ArrayList<Sach> getSA() {
        try {
            String sql = "select * from tbSach";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            tbSach.clear();
            while (rs.next()){
                Sach s = new Sach(
                        rs.getString("MaS"),
                        rs.getString("TenS"),
                        rs.getString("NhaXB"),
                        rs.getInt("NamXB"),
                        rs.getDouble("GiaB")
                );
                tbSach.add(s);
            }
            return tbSach;
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

    }

    @Override
    public ArrayList<Sach> getSAbyNXBGB(String nhaxb, double giab) {
        try {
            String sql = "select * from tbSach where NhaXB = ? and GiaB = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nhaxb);
            pstmt.setDouble(2, giab);
            ResultSet rs = pstmt.executeQuery();
            tbSach.clear();
            while (rs.next()){
                Sach s = new Sach(
                        rs.getString("MaS"),
                        rs.getString("TenS"),
                        rs.getString("NhaXB"),
                        rs.getInt("NamXB"),
                        rs.getDouble("GiaB")
                );
                tbSach.add(s);
            }
            return  tbSach;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi", JOptionPane.ERROR_MESSAGE);
            return null;

        }
    }
}
