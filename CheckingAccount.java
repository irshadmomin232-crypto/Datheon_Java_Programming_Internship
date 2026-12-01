public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double initialBalance, int pin, double overdraftLimit) {
        super(accountNumber, initialBalance, pin);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Transaction failed! Exceeds overdraft limit of ₹" + overdraftLimit);
        }
        balance -= amount;
        transactionLog.add(new Transaction("WITHDRAW (Checking)", amount, balance));
        System.out.println("Successfully withdrew ₹" + amount);
    }
}