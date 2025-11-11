class Vehicle{
    String make;
    String model;
    int year;
    String fuel;

    Vehicle(String make,String model,int year,String fuel){
        this.make=make;
        this.model=model;
        this.year=year;
        this.fuel=fuel;
    }

    double getFuelEfficiency(){
        return 0.0;
    }
    double CalculateDistance(double fuel){
        return fuel*getFuelEfficiency();
    }
    double getMaxSpeed(){
        return 0.0;
    }
     void displayInfo() {
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year + ", Fuel: " + fuel);
    }
}
class Truck extends Vehicle{
    Truck(String make,String model,int year,String fuel){
        super(make, model, year, fuel);
    }
    @Override
    double getFuelEfficiency(){
        return 6.0;
    }
    @Override
    double getMaxSpeed(){
        return 24.0;
    }
}

class Car extends Vehicle{
   Car(String make,String model,int year,String fuel){
        super(make, model, year, fuel);
    } 
    @Override
    double getFuelEfficiency(){
        return 18.0;
    }
    @Override
    double getMaxSpeed(){
        return 190.0;
    }
}
class Motorcycle extends Vehicle{
   Motorcycle(String make,String model,int year,String fuel){
        super(make, model, year, fuel);
    }  
    @Override
    double getFuelEfficiency(){
        return 40.0;
    }
    @Override
    double getMaxSpeed(){
        return 150.0;
    }
}
public class Inheritance9 {
    public static void main(String[] args) {
        System.out.println("===Truck Info===");
        Truck t = new Truck("Scania","R-series",2021,"Diesel");
        t.displayInfo();
        System.out.println("Fuel Efficiency: "+t.fuel+" km/l");
        System.out.println("Distance for "+t.CalculateDistance(40)+"km/l");
        System.out.println("Max Speed: "+t.getMaxSpeed()+"km/h");
        System.out.println();

        System.out.println("===Car Info===");
        Car c = new Car("Honda", "Civic", 2023, "Petrol");
        c.displayInfo();
        System.out.println("Fuel Efficiency: "+c.fuel+" km/l");
        System.out.println("Distance for "+c.CalculateDistance(40)+"km/l");
        System.out.println("Max Speed: "+c.getMaxSpeed()+"km/h");
        System.out.println();

        System.out.println("===Motorcycle Info===");
        Motorcycle m = new Motorcycle("Suzuki", "Gixxer", 2022, "Petrol");
        m.displayInfo();
        System.out.println("Fuel Efficiency: "+t.fuel+" km/l");
        System.out.println("Distance for "+t.CalculateDistance(10)+"km/l");
        System.out.println("Max Speed: "+t.getMaxSpeed()+"km/h");
        System.out.println();
    }
}
