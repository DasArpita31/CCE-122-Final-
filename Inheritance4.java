class Employee{
    String name;
    double salary;

    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    void work(){
        System.out.println(name+" is working");
    }
    void getSalary(){
        System.out.println("Salary:$"+salary);
    }
}

class HRManager extends Employee{
    HRManager(String name,double salary){
        super(name,salary);
    }
    @Override
    void work(){
        System.out.println(name+" is managing HR tasks.");
    }
    void addEmployee(String employeename){
        System.out.println(name+" added a new employee: "+employeename);
    }
}
public class Inheritance4 {
    public static void main(String[] args) {
        Employee e = new Employee("John", 5000.0);
        e.work();
        e.getSalary();
        HRManager h = new HRManager("ALice", 70000.0);
        h.work();
        h.addEmployee("Bob");
        h.getSalary();
    }
}
