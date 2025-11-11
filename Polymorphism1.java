class ShapeP1{
    void show(){
        System.out.println("This is a shape");
    }
    void getInfo(){
        System.out.println("This method is defined in the shape class");
    }
}
class CircleP1 extends ShapeP1{
    @Override
    void show(){
        System.out.println("This is a circle");
    }
}
class RectangleP1 extends ShapeP1{
    @Override
    void show(){
        System.out.println("This is a rectangle");
    }
}
public class Polymorphism1 {
    public static void main(String[] args) {
        CircleP1 c = new CircleP1();
        c.show();
        
        RectangleP1 r = new RectangleP1();
        r.show();


    }
}
