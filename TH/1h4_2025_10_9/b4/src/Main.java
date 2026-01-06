import javax.swing.*;
import java.awt.*;

class DemoSwing extends JFrame{
    public DemoSwing(){
        setTitle("ngu");
        setSize(500, 500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);


        setLayout(new FlowLayout());
        for (int i = 1; i <= 20; i++){
              add(new Button("Button" + i));
        }
    }
}


public class Main {
    public static void main(String[] args) {
        new DemoSwing();
    }
}