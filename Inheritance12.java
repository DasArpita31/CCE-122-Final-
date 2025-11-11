class Parent{

    private void displayP(){
        System.out.println("This is parent class");
    }
}
class Child extends Parent{
    void displayC(){
        System.out.println("This is child class");
    }

}
public class Inheritance12 {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.displayP();
        Child c = new Child();
        c.displayC();
        c.displayP();
    }
}
