
abstract class Attendance {

    String employeeName;
    final String policyCode;

    int totalDays;
    int presentDays;
    double dailySalary;

    Attendance(String name, String policyCode,
               int totalDays, int presentDays,
               double dailySalary) {

        this.employeeName = name;
        this.policyCode = policyCode;
        this.totalDays = totalDays;
        this.presentDays = presentDays;
        this.dailySalary = dailySalary;
    }

    void recordAttendance() {
        System.out.println("Attendance recorded for " +
            employeeName);
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("\nEmployee Name: " + employeeName);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Total Days: " + totalDays);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " +
            (totalDays - presentDays));
        System.out.println("Salary Deduction: " +
            calculateDeduction());
    }
}

class PermanentEmployee extends Attendance {

    PermanentEmployee(String name, String code,
                      int total, int present, double salary) {
        super(name, code, total, present, salary);
    }

    @Override
    double calculateDeduction() {
        int absent = totalDays - presentDays;
        return absent * dailySalary;
    }
}

class ContractEmployee extends Attendance {

    ContractEmployee(String name, String code,
                     int total, int present, double salary) {
        super(name, code, total, present, salary);
    }

    @Override
    double calculateDeduction() {
        int absent = totalDays - presentDays;
        return absent * dailySalary * 1.5;
    }
}

public class EmployeeAttendance {
    public static void main(String[] args) {

        Attendance a1 = new PermanentEmployee(
            "Arun", "PER101", 30, 27, 1000);

        Attendance a2 = new ContractEmployee(
            "Kumar", "CON102", 30, 25, 800);

        a1.recordAttendance();
        a1.generateReport();

        a2.recordAttendance();
        a2.generateReport();
    }
}
