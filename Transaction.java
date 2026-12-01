import java.time.LocalDateTime;

public class Transaction {
    private LocalDateTime timestamp;
    private String type;
    private double amount;
    private double resultingBalance;

    public Transaction(String type, double amount, double resultingBalance) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.resultingBalance = resultingBalance;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + type + " : ₹" + amount + " | Balance After: ₹" + resultingBalance;
    }
}