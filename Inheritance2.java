class Vehicle{
public void drive(){
    System.out.println("Driving");
}
}
class Car extends Vehicle{
    @Override
    public void drive(){
        System.out.println("Repairing a car");
    }
}
public class Inheritance2 {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.drive();
        Car c = new Car();
        c.drive();
    }
}
