
abstract class Payment {

    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    // Common validation method
    boolean validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction is valid");
            return true;
        } else {
            System.out.println("Invalid transaction amount");
            return false;
        }
    }

    abstract void processPayment();

    void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("Credit Card Payment Processed");
        }
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("UPI Payment Processed");
        }
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("Net Banking Payment Processed");
        }
    }
}

public class EcommercePayment {
    public static void main(String[] args) {

        Payment p1 = new CreditCard("TXN101", 5000);
        Payment p2 = new UPI("TXN102", 2000);
        Payment p3 = new NetBanking("TXN103", 3000);

        p1.displayTransaction();
        p1.processPayment();

        System.out.println();

        p2.displayTransaction();
        p2.processPayment();

        System.out.println();

        p3.displayTransaction();
        p3.processPayment();
    }
}
