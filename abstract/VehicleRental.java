
abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void displayDetails() {
        System.out.println("Registration Number: " +
            registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Car("TN01AB1234", 2000);
        Vehicle v2 = new Bike("TN02CD5678", 500);

        v1.displayDetails();
        System.out.println("Car Rent: " +
            v1.calculateRental(3));

        System.out.println();

        v2.displayDetails();
        System.out.println("Bike Rent: " +
            v2.calculateRental(3));
    }
}

