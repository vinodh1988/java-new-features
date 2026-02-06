sealed class Employee permits Manager, Developer {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }
}
final class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }

    void manage() {
        System.out.println(name + " is managing the team.");
    }
}
final class Developer extends Employee {
    Developer(String name, double salary) {
        super(name, salary);
    }

    void develop() {
        System.out.println(name + " is writing code.");
    }
}

public class Sealed {
    public static void main(String[] args) {
        Employee emp1 = new Manager("Alice", 90000);
        Employee emp2 = new Developer("Bob", 80000);

        System.out.println(emp1.name + "'s Salary: " + emp1.getSalary());
        System.out.println(emp2.name + "'s Salary: " + emp2.getSalary());

        ((Manager) emp1).manage();
        ((Developer) emp2).develop();
    }
}