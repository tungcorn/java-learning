public class ResizableCircle extends Circle implements Resizable {
    public ResizableCircle(double radius){
        super(radius);

    }
    public double resize(int percent){
        this.radius = this.radius * percent / 100;
        return getArea();
    }
}
