package QLCB;

import javax.swing.*;
import java.sql.SQLException;
import java.util.Scanner;

public class Test_insertCB {
    public static void doInsertCB(Canbo cb){
        QLCB qlcb = new QLCB();
        qlcb.getCon();
        try{
            qlcb.insertCB(cb);
            JOptionPane.showMessageDialog(null, "Thêm thành công", "tb", JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Thêm không thành công", "tb", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("STK: ");
        String stk = sc.nextLine();

        System.out.println("Ho ten: ");
        String hoten = sc.nextLine();

        System.out.println("Gioi tinh");
        String gt = sc.nextLine();

        System.out.println("Dia chi");
        String dc = sc.nextLine();

        System.out.println("Luong: ");
        double luong = sc.nextDouble();

        Canbo cb = new Canbo(stk, hoten, gt, dc, luong);
        doInsertCB(cb);
    }
}
