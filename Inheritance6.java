class Animal6{
    public void move(){
        System.out.println("Animal is moving");
    }
}
class Cheetah extends Animal6{
    @Override
    public void move(){
        System.out.println("Running");
    }
}
public class Inheritance6 {
    public static void main(String[] args) {
        Animal6 a = new Animal6();
        a.move();
        Cheetah c = new Cheetah();
        c.move();
    }
}
