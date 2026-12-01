public class SavingsAccount extends Account {
    private double interestRate; // e.g., 4%

    public SavingsAccount(String accountNumber, double initialBalance, int pin, double interestRate) {
        super(accountNumber, initialBalance, pin);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance - amount < 500) { // Minimum balance rule for Savings
            throw new InsufficientFundsException("Insufficient funds! Minimum balance of ₹500 must be maintained.");
        }
        balance -= amount;
        transactionLog.add(new Transaction("WITHDRAW (Savings)", amount, balance));
        System.out.println("Successfully withdrew ₹" + amount);
    }

    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        transactionLog.add(new Transaction("INTEREST ADDED", interest, balance));
        System.out.println("Interest added: ₹" + interest);
    }
}