import java.io.Serializable;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String pin;
    private double balance;

    public Account(String id, String pin, double initialBalance) {
        this.id = id;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
    public boolean checkPin(String inputPin) { return this.pin.equals(inputPin); }

    // Core logic for adding money
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    // Core logic for removing money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}