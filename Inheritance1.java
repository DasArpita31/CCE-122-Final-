class Animal{
   public void makeSound(){
        System.out.println("Sound");
    }
}
class Cat extends Animal{
    @Override
   public void makeSound() {
      System.out.println("bark");  
    }

}
public class Inheritance1 {
    public static void main(String[] args) {
        Animal obj1 = new Animal();
        obj1.makeSound();
        Cat obj2 = new Cat();
        obj2.makeSound();
    }
}
