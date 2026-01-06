//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Circle c1 = new Circle();
//        System.out.println("The circle has radius of " + c1.getRadius() + " and area of " + c1.getArea());
//        Circle c2 = new Circle(2.0);
//        System.out.println("The circle has radius of " + c2.getRadius() + " and area of " + c2.getArea());
        Circle c1 = new Circle(5);
        System.out.println(c1.toString());
        Circle c2 = new Circle(1.2);
        System.out.println(c2.toString());
        System.out.println(c2);
        System.out.println("Operator '+' invokes toString(): " + c2);

    }
}