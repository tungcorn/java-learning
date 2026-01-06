public class TestResizableCircle {
    public static void main(String[] args) {
//        Circle c1 = new Circle(5);
//        System.out.println(c1.getArea());
        ResizableCircle resizableCircle = new ResizableCircle(5);
        System.out.println("Area of circle before resize: " + resizableCircle.getArea());
        System.out.println("Area of circle after resize by 50%: " + resizableCircle.resize(50));
        System.out.println("Area of circle after resize by 200%: " + resizableCircle.resize(400));
    }
}
