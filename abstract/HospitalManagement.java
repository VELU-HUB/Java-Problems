
abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}

class Inpatient extends Patient {

    double roomCharge;
    double treatmentCharge;
    int days;

    Inpatient(int id, String name, double roomCharge,
              double treatmentCharge, int days) {
        super(id, name);
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
        this.days = days;
    }

    @Override
    double calculateTreatmentCharge() {
        return (roomCharge * days) + treatmentCharge;
    }

    @Override
    void displayRecord() {
        System.out.println("\nInpatient Details");
        super.displayRecord();
        System.out.println("Total Charge: " +
            calculateTreatmentCharge());
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineCharge;

    Outpatient(int id, String name,
               double consultationFee, double medicineCharge) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }

    @Override
    void displayRecord() {
        System.out.println("\nOutpatient Details");
        super.displayRecord();
        System.out.println("Total Charge: " +
            calculateTreatmentCharge());
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Patient p1 = new Inpatient(
            201, "Ravi", 2000, 5000, 3);

        Patient p2 = new Outpatient(
            202, "Mani", 500, 1000);

        p1.displayRecord();
        p2.displayRecord();
    }
}
