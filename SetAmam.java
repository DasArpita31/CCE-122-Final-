class ShapeA{
    public void show(){
        System.out.println("This is a Shape");
    }
    public void getInfo(){
        System.out.println("This method is defined in the shape class");
    }
}
class CircleA extends ShapeA{
@Override
public void show(){
    System.out.println("This is a Circle");
}

}

class RectangleA extends ShapeA{
@Override
public void show(){
    System.out.println("This is a Rectangle");
}
}
public class SetAmam {
   public static void main(String[] args) {
    ShapeA c = new CircleA();
    c.show();
    c.getInfo();
    ShapeA r = new RectangleA();
    r.show();
    r.getInfo();
   } 
}
