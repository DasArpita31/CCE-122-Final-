class Person{
    String first;
    String last;
    Person(String first,String last){
        this.first=first;
        this.last=last;
    }
    String getFirstname(){
        return first;
    }
    String getLastName(){
        return last;
    }

}
class Employee7 extends Person{
    String employeeId;
    String jobTitle;
    Employee7(String first,String last,String employeeId,String jobTitle){
        super(first, last);
        this.employeeId=employeeId;
        this.jobTitle=jobTitle;

    }
    @Override
    String getLastName(){
        return super.getLastName();
    }
     String getEmployeeId(){
        return employeeId;
    }
}
public class Inheritance7 {
    public static void main(String[] args) {
       Person p = new Person("Jane", "Doe");
       System.out.println("Person: "+p.getFirstname()+" "+p.getLastName());
       Employee7 e = new Employee7("Jane", "Smith", "E456", "Manager");
       System.out.println("Employee: "+p.getFirstname()+" "+e.getLastName()+"("+e.jobTitle+")");
       System.out.println("Employee ID: "+e.employeeId);
    } 
}
