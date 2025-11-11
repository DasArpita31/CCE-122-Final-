class Employee {
    String name;
    String address;
    double salary;
    String jobTitle;

    Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    double calculateBonus() {
        return 0.0;
    }

    void generatePerformanceReport() {
        System.out.println("General employee performance report.");
    }

    void manageProject() {
        System.out.println(name + " is assigned to a project.");
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Salary: $" + salary);
        System.out.println("Job Title: " + jobTitle);
    }
}

class Manager extends Employee {
    Manager(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.20;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println("Manager Report for " + name + ": Excellent leadership and planning.");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is managing the entire project and leading the team.");
    }
}

class Developer extends Employee {
    Developer(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println("Developer Report for " + name + ": Good coding and debugging skills.");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is developing key modules of the project.");
    }
}

class Programmer extends Employee {
    Programmer(String name, String address, double salary, String jobTitle) {
        super(name, address, salary, jobTitle);
    }

    @Override
    double calculateBonus() {
        return salary * 0.08;
    }

    @Override
    void generatePerformanceReport() {
        System.out.println("Programmer Report for " + name + ": Efficient in writing clean code.");
    }

    @Override
    void manageProject() {
        System.out.println(name + " is writing and testing code for assigned tasks.");
    }
}

public class Inheritance10 {
    public static void main(String[] args) {
        Manager m = new Manager("Alice", "123 Business Rd", 90000, "Manager");
        Developer d = new Developer("Bob", "456 Code Ave", 75000, "Developer");
        Programmer p = new Programmer("Charlie", "789 Dev Blvd", 65000, "Programmer");

        System.out.println("=== Manager ===");
        m.displayInfo();
        m.generatePerformanceReport();
        m.manageProject();
        System.out.println("Bonus: $" + m.calculateBonus());
        System.out.println();

        System.out.println("=== Developer ===");
        d.displayInfo();
        d.generatePerformanceReport();
        d.manageProject();
        System.out.println("Bonus: $" + d.calculateBonus());
        System.out.println();

        System.out.println("=== Programmer ===");
        p.displayInfo();
        p.generatePerformanceReport();
        p.manageProject();
        System.out.println("Bonus: $" + p.calculateBonus());
    }
}
