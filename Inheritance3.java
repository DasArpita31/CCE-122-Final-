class Shape{
    public double getArea(){
        System.out.println("Calculating area in shape class");
        System.out.print("Generic Shape class:");
        return 0.0;
    }
}
class Rectangle extends Shape{
    double length;
    double width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    @Override
    public double getArea(){
        double area =  length * width;
       System.out.print("Rectangle Area:");
       return area; 
    }
}
public class Inheritance3 {
    public static void main(String[] args) {
        Shape sh =new Shape();
        System.out.println(sh.getArea());
        Rectangle r= new Rectangle(10.00,20.00);
        System.out.println(r.getArea());
    }
}
