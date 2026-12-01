import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected int pin;
    protected List<Transaction> transactionLog;

    public Account(String accountNumber, double initialBalance, int pin) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.pin = pin;
        this.transactionLog = new ArrayList<>();
    }

    public boolean verifyPin(int inputPin) throws InvalidPINException {
        if (this.pin != inputPin) {
            throw new InvalidPINException("Error: Invalid PIN entered!");
        }
        return true;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionLog.add(new Transaction("DEPOSIT", amount, balance));
            System.out.println("Successfully deposited ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public abstract void withdraw(double amount) throws InsufficientFundsException;

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionLog() {
        return transactionLog;
    }
}