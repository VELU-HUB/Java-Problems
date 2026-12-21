
abstract class BankAccount {

    final int accountNumber;
    double balance;

    static final double MIN_BALANCE = 1000;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid deposit");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class SecureBanking {
    public static void main(String[] args) {

        BankAccount a1 = new SavingsAccount(1001, 10000);
        BankAccount a2 = new CurrentAccount(1002, 15000);

        a1.deposit(2000);
        a1.withdraw(3000);
        a1.displayBalance();

        System.out.println();

        a2.deposit(1000);
        a2.withdraw(5000);
        a2.displayBalance();
    }
}

