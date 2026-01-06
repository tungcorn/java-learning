package GCD;

import javax.swing.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.sql.*;

public class XL implements ICD{

    Connection conn;
    ArrayList <CD> listCD;

    public XL(){
        listCD = new ArrayList<>();
    }

    @Override
    public void getCon() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=QLCD;integratedSecurity=true;encrypt=false;trustServerCertificate=true";
            conn = DriverManager.getConnection(url);
            System.out.println("thanh cong");
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public ArrayList<CD> printCD() {
        try {
            String sql = "select * from tbCD";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            listCD.clear();
            while(rs.next()){
                CD cd = new CD(
                        rs.getString("maCD"),
                        rs.getString("tenCD"),
                        rs.getString("casi"),
                        rs.getInt("sobaihat"),
                        rs.getDouble("giatien")
                );
                listCD.add(cd);
            }
            return listCD;
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi select", JOptionPane.ERROR_MESSAGE);
            return  null;
        }
    }

    @Override
    public Double sumPrice() {
        return 0.0;
    }

    @Override
    public void addCD(CD cd) {
        try {
            String sql = "insert into tbCD values (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, cd.getMaCD());
            pstmt.setString(2, cd.getTenCD());
            pstmt.setString(3, cd.getCasi());
            pstmt.setInt(4, cd.getSobaihat());
            pstmt.setDouble(5, cd.getGiatien());
            pstmt.executeUpdate();
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi insert", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public ArrayList<CD> TimCD(String macd) {
        try {
            String sql = "select * from tbCD where maCD = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, macd);
            ResultSet rs = pstmt.executeQuery();
            listCD.clear();
            while(rs.next()){
                CD cd = new CD(
                        rs.getString("maCD"),
                        rs.getString("tenCD"),
                        rs.getString("casi"),
                        rs.getInt("sobaihat"),
                        rs.getDouble("giatien")
                );
                listCD.add(cd);
            }
            return listCD;
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage(), "loi tim", JOptionPane.ERROR_MESSAGE);
            return  null;
        }
    }

}
