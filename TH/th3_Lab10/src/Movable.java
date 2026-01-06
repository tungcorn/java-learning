abstract public class Movable {
    abstract void moveUp();
    abstract void moveDown();
    abstract void moveLeft();
    abstract void moveRight();

}
class MovablePoint extends Movable {
    int x, y, xSpeed, ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public String toString() {
        return "MovablePoint{" +
                "x=" + x +
                ", y=" + y +
                ", xSpeed=" + xSpeed +
                ", ySpeed=" + ySpeed +
                '}';
    }
    public void moveUp(){
        y+=ySpeed;
    }
    public void moveDown(){
        y-=ySpeed;
    }
    public void moveLeft(){
        x-=xSpeed;
    }
    public void moveRight() {
        x += xSpeed;
    }

}

class MovableCircle extends Movable {
    int radius;
    MovablePoint center;
    public MovableCircle(int x, int y, int xSpeed, int ySpeed, int radius) {
        this.center = new MovablePoint(x, y, xSpeed, ySpeed);
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "MovableCircle{" +
                "radius=" + radius +
                ", center=" + center +
                '}';
    }

    void moveUp(){
        center.moveUp();
    }
    void moveDown(){
        center.moveDown();
    }
    void moveLeft(){
        center.moveLeft();
    }
    void moveRight() {
        center.moveRight();
    }
}

class MovableRectangle extends Movable {
    MovablePoint topLeft;
    MovablePoint bottomRight;

    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        this.topLeft = new MovablePoint(x1, y1, xSpeed, ySpeed);
        this.bottomRight = new MovablePoint(x2, y2, xSpeed, ySpeed);
    }

    @Override
    public String toString() {
        return "MovableRectangle{" +
                "topLeft=" + topLeft +
                ", bottomRight=" + bottomRight +
                '}';
    }
    void moveUp(){
        topLeft.moveUp();
        bottomRight.moveUp();
    }
    void moveDown(){
        topLeft.moveDown();
        bottomRight.moveDown();
    }
    void moveLeft(){
        topLeft.moveLeft();
        bottomRight.moveLeft();
    }
    void moveRight() {
        topLeft.moveRight();
        bottomRight.moveRight();
    }
}
