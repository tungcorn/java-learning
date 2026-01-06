//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class DemoAwt{
    public DemoAwt(){
        Frame fr = new Frame("ngu");

        Button btn = new Button();
        btn.setSize(100, 100);
        btn.setBackground(Color.red);
        btn.setLocation(100, 300);

        Label lb1 = new Label("cho khanh ngu đeo chiu duoc");
        lb1.setSize(300, 50);
        lb1.setLocation(100, 100);
        lb1.setBackground(Color.yellow);

        TextField tf1 = new TextField();
        tf1.setSize(300, 50);
        tf1.setLocation(400, 100);
        tf1.setBackground(Color.white);

        fr.setLayout(null);
        fr.setVisible(true);
        fr.setLocation(512, 0);
        fr.setSize(1024, 1024);
        Color c = new Color(100, 50, 20);
        fr.setBackground(c);

        fr.add(btn);
        fr.add(lb1);
        fr.add(tf1);

    }
}

class DemoSwing{
    public DemoSwing(){
        JFrame fr = new JFrame("Swing");

        ButtonGroup btngrp = new ButtonGroup();

        JButton btn = new JButton();
        btn.setSize(100, 100);
        btn.setBackground(Color.red);
        btn.setLocation(100, 300);

        JLabel lb1 = new JLabel("cho khanh ngu đeo chiu duoc");
        lb1.setSize(300, 50);
        lb1.setLocation(100, 100);

        JTextField tf1 = new JTextField();
        tf1.setSize(300, 50);
        tf1.setLocation(400, 100);
        tf1.setBackground(Color.white);

        JCheckBox cb1 = new JCheckBox("toan");
        cb1.setBounds(20, 20, 200, 200);

        JRadioButton rb1 = new JRadioButton("nam");
        rb1.setBounds(20, 100, 50, 50);

        String[] cbl = {"36", "98", "99" , "18"};
        JComboBox<String> cb = new JComboBox<>(cbl);
        cb.setBounds(400, 200, 200, 50);

        String[] li = {"STT", "MSV", "Họ tên", "Địa chỉ", "SĐT"};
        DefaultTableModel dtm = new DefaultTableModel(li, 0);
        JTable tb = new JTable(dtm);
        JScrollPane sp = new JScrollPane(tb);
        sp.setBounds(20, 450, 400, 400);

        fr.setLayout(null);
        fr.setVisible(true);
        fr.setLocation(512, 0);
        fr.setSize(1024, 1024);
        Color c = new Color(100, 50, 20);
        fr.setBackground(c);
        fr.getContentPane().setBackground(c);

        fr.add(btn);
        fr.add(lb1);
        fr.add(tf1);
        fr.add(cb1);
        fr.add(cb);
        fr.add(sp);
    }
}

public class Main {
    public static void main(String[] args) {
//        new DemoAwt();
        new DemoSwing();
    }
}