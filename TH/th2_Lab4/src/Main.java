//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(3, 0);
        MyPoint p2 = new MyPoint(0, 4);
        System.out.println(p1.distance(5, 6));
        System.out.println(p1.distance(p2));
        MyTriangle t1 = new MyTriangle(1, 3, 6, 8, -5, -9);
        System.out.println(t1);
        System.out.println(t1.getPerimeter());
        System.out.println(t1.printType());
    }
}