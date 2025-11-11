class Shape8{
    double getPerimeter(){
        System.out.println("Calculating perimeter in Shape class");
        return 0.0;
    }
    double getArea(){
        System.out.println("Calculating area in Shape class");
        return 0.0;
    }
}
class Circle extends Shape8{
    double radius;
    Circle(double radius){
        this.radius=radius;
    }
    @Override
    double getPerimeter(){
        return 2*Math.PI*radius;
    }
    double getArea(){
        return Math.PI*radius*radius;
    }
}

public class Inheritance8 {
    public static void main(String[] args) {
        Shape8 s = new Shape8();
        System.out.println("Generic Shape Perimeter:"+s.getPerimeter());
        System.out.println("Generic Shape area:"+s.getArea());
        System.out.println();
        Circle c = new Circle(5.0);
        System.out.println("Circle Perimeter: "+c.getPerimeter());
        System.out.println("Circle Area: "+c.getArea());
        
    }
    
}
