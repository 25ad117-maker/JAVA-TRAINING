package oops;
abstract class Bank {

    String name;
    int accountNumber;
    double balance;

    
    Bank(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    
    abstract void upiPayment(double amount);
    abstract void creditCard(double amount);
    abstract void netBanking(double amount);

    
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class Customer extends Bank {

    
    Customer(String name, int accountNumber, double balance) {
        super(name, accountNumber, balance);
    }

    
    @Override
    void upiPayment(double amount) {
        if (amount <= balance && amount > 0) {
            balance = balance - amount;
            System.out.println("UPI Payment Successful: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    
    @Override
    void creditCard(double amount) {
        if (amount > 0) {
            System.out.println("Credit Card Payment Successful: " + amount);
        } else {
            System.out.println("Invalid Amount");
        }
    }

    
    @Override
    void netBanking(double amount) {
        if (amount <= balance && amount > 0) {
            balance = balance - amount;
            System.out.println("Net Banking Payment Successful: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}


public class atm {

    public static void main(String[] args) {

        Bank b = new Customer("Arun", 101, 10000);

        System.out.println("----- BANK DETAILS -----");
        b.display();

        System.out.println("\n----- PAYMENT METHODS -----");

        b.upiPayment(1000);
        b.creditCard(2000);
        b.netBanking(1500);

        System.out.println("\n----- FINAL BALANCE -----");
        b.display();
    }
}

