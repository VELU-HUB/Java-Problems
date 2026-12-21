
abstract class Employee {

    final int employeeId;
    String name;

    // Constructor
    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // Abstract method
    abstract double calculateSalary();

    // Common display method
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
    }
}

// First child class
class TeachingStaff extends Employee {

    double basicSalary;
    double allowance;

    TeachingStaff(int id, String name,
                  double basicSalary, double allowance) {

        super(id, name);

        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }

    @Override
    void displayDetails() {
        System.out.println("\nTeaching Staff Details");
        super.displayDetails();
        System.out.println("Salary: " + calculateSalary());
    }
}

// Second child class
class AdministrativeStaff extends Employee {

    double basicSalary;
    double bonus;

    AdministrativeStaff(int id, String name,
                        double basicSalary, double bonus) {

        super(id, name);

        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }

    @Override
    void displayDetails() {
        System.out.println("\nAdministrative Staff Details");
        super.displayDetails();
        System.out.println("Salary: " + calculateSalary());
    }
}

// Main class
public class UniversityEmployee {

    public static void main(String[] args) {

        Employee e1 = new TeachingStaff(
            101, "Arun", 30000, 5000
        );

        Employee e2 = new AdministrativeStaff(
            102, "Kumar", 25000, 3000
        );

        e1.displayDetails();
        e2.displayDetails();
    }
}
