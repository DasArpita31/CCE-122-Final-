class Member13{
    String name;
    int age;
    String phoneNumber;
    String address;
    double salary;

    Member13(String name, int age, String phoneNumber, String address, double salary) {
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.salary = salary;
    }
    void printSalary(){
        System.out.println("Saalary:"+salary);
    }
}
class Employee13 extends Member13{
    String specialization;
      Employee13(String name, int age, String phoneNumber, String address, double salary, String specialization) {
        super(name, age, phoneNumber, address, salary);
        this.specialization = specialization;
    }
}
class Manager13 extends Member13{
    String department;
     Manager13(String name, int age, String phoneNumber, String address, double salary, String department) {
        super(name, age, phoneNumber, address, salary);
        this.department = department;
    }
}
public class Inheritance13 {
    public static void main(String[] args) {
        Employee13 e = new Employee13("Alice", 28, "0123456789", "123 Main Street", 50000.0, "Software Development");

        Manager13 m = new Manager13("Bob", 40, "0987654321", "456 Office Avenue", 80000.0, "IT Operations");

        System.out.println("---Employee Details---");
        System.out.println("Name:"+e.name);
        System.out.println("Age:"+e.age);
        System.out.println("Phone Number:"+e.phoneNumber);
        System.out.println("Address:"+e.address);
        System.out.println("Specialization:"+e.specialization);
        e.printSalary();

        System.out.println("---Manager Details---");
        System.out.println("Name:"+m.name);
        System.out.println("Age:"+m.age);
        System.out.println("Phone Number:"+m.phoneNumber);
        System.out.println("Address:"+m.address);
        System.out.println("Specialization:"+m.department);
        m.printSalary();

    }
}
