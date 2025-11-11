class Shape5{
    void draw(){
        System.out.println("Draw a shape");
    }
    double CalculateArea(){
        return 0;
    }
}
class Circle5 extends Shape5{
    double radius;
    Circle5(double radius){
        this.radius=radius;
    }
    @Override
    void draw(){
        System.out.println("Draw a Circle");
    }
}
class Cylinder extends Shape5{
    double radius,height;

    Cylinder(double radius,double height){
        this.radius=radius;
        this.height=height;
    }
    @Override
    void draw(){
        System.out.println("Draw a Cylinder");
    }
    @Override
    double CalculateArea() {
        return 2*Math.PI*radius*(height+radius);
    }
}
public class SetDmam {
    public static void main(String[] args) {
       Circle5 ci = new Circle5(5.5);
       ci.draw();
       Cylinder cy = new Cylinder(5.6, 7.8) ;
       cy.draw();
       System.out.println("Area of the cylinder:"+cy.CalculateArea());
    } 
}
