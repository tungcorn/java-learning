//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Movable m1 = new MovablePoint(5, 6 ,10, 12);
//        System.out.println(m1);
//        m1.moveLeft();
//        System.out.println(m1);
//
//        Movable m2 = new MovableCircle(2, 1, 2 , 20, 5);
//        System.out.println(m2);
//        m2.moveRight();
//        System.out.println(m2);

        Movable m3 = new MovableRectangle(2, 6, 7, 4, 10, 20);
        System.out.println(m3);
        m3.moveDown();
        System.out.println(m3);
    }
}