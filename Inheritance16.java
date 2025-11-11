class Shape16{
    void display(){
        System.out.println("This is shape");
    }
}
class Rectangle16 extends Shape16{
    void showRec(){
        System.out.println("This is rectangle shape");
}
}
class Circle extends Shape16{
    void showCir(){
        System.out.println("This is circle shape");
    }
}
class Square16 extends Rectangle16{
    void showSqr(){
        System.out.println("Square is a rectangle");
    }
}
public class Inheritance16 {
    public static void main(String[] args) {
        Square16 s = new Square16();
        s.display();
        s.showRec();
    }
}
