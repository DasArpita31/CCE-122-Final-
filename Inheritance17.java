class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
}

class Quadrilateral {
    private Point p1, p2, p3, p4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }
    public Point getP3() { return p3; }
    public Point getP4() { return p4; }
}

class Trapezoid extends Quadrilateral {
    public Trapezoid(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    public double area() {
        Point p1 = getP1();
        Point p2 = getP2();
        Point p3 = getP3();
        Point p4 = getP4();

        double height = Math.abs(p3.getY() - p1.getY());
        double base1 = Math.abs(p2.getX() - p1.getX());
        double base2 = Math.abs(p3.getX() - p4.getX());

        return 0.5 * (base1 + base2) * height;
    }
}

class Parallelogram extends Trapezoid {
    public Parallelogram(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        Point p1 = getP1();
        Point p2 = getP2();
        Point p3 = getP3();

        double base = Math.abs(p2.getX() - p1.getX());
        double height = Math.abs(p3.getY() - p2.getY());
        return base * height;
    }
}

class Rectangle extends Parallelogram {
    public Rectangle(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        Point p1 = getP1();
        Point p2 = getP2();
        Point p3 = getP3();

        double length = Math.abs(p2.getX() - p1.getX());
        double width = Math.abs(p3.getY() - p2.getY());
        return length * width;
    }
}

class Square extends Rectangle {
    public Square(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        Point p1 = getP1();
        Point p2 = getP2();

        double side = Math.abs(p2.getX() - p1.getX());
        return side * side;
    }
}

public class Inheritance17{
    public static void main(String[] args) {
        Trapezoid t = new Trapezoid(
                new Point(0, 0), new Point(6, 0),
                new Point(4, 4), new Point(2, 4)
        );
        Parallelogram p = new Parallelogram(
                new Point(0, 0), new Point(5, 0),
                new Point(4, 4), new Point(1, 4)
        );
        Rectangle r = new Rectangle(
                new Point(0, 0), new Point(4, 0),
                new Point(4, 3), new Point(0, 3)
        );
        Square s = new Square(
                new Point(0, 0), new Point(2, 0),
                new Point(2, 2), new Point(0, 2)
        );

        System.out.printf("Trapezoid Area: %.2f%n", t.area());
        System.out.printf("Parallelogram Area: %.2f%n", p.area());
        System.out.printf("Rectangle Area: %.2f%n", r.area());
        System.out.printf("Square Area: %.2f%n", s.area());
    }
}
