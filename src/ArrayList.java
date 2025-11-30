// 1. The Base Class
class Employee {
    protected String name;
    protected String id;
    protected double salary;

    public Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // The toString method returns a string representation of the object
    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Salary: $" + salary;
    }
}

// 2. The Subclass Manager (Inherits from Employee)
class Manager extends Employee {
    protected String department;

    public Manager(String name, String id, double salary, String department) {
        // Pass the first 3 values up to the Employee constructor
        super(name, id, salary);
        this.department = department;
    }

    @Override
    public String toString() {
        // Call the parent's toString first, then add the department
        return super.toString() + ", Dept: " + department;
    }
}

// 3. The Subclass Executive (Inherits from Manager)
class Executive extends Manager {
    private double bonus;

    public Executive(String name, String id, double salary, String department, double bonus) {
        // Pass values up to the Manager constructor
        super(name, id, salary, department);
        this.bonus = bonus;
    }

    @Override
    public String toString() {
        // Call the Manager's toString first, then add the bonus
        return super.toString() + ", Bonus: $" + bonus;
    }
}

// 4. The Test Program
public class ArrayList {
    public static void main(String[] args) {
        System.out.println("--- Company Records ---");

        // Create an instance of each
        Employee emp = new Employee("John Doe", "E001", 50000);
        Manager mgr = new Manager("Alice Smith", "M001", 80000, "Sales");
        Executive exec = new Executive("Bob Jones", "X001", 120000, "Operations", 15000);

        // Print details (this automatically calls the toString() method)
        System.out.println(emp);
        System.out.println(mgr);
        System.out.println(exec);
    }
}
