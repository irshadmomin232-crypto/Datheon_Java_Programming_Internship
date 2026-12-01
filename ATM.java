import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Setup sample customer and accounts
        Customer customer = new Customer("Irshad Momin");
        SavingsAccount savings = new SavingsAccount("SAV123", 5000.0, 1234, 4.0);
        CheckingAccount checking = new CheckingAccount("CHK987", 2000.0, 4321, 1000.0);

        customer.addAccount(savings);
        customer.addAccount(checking);

        System.out.println("=== Welcome to Datheon Bank ATM ===");
        System.out.println("Account holder: " + customer.getName());

        while (true) {
            System.out.println("\nSelect Account Type:");
            System.out.println("1. Savings Account (PIN: 1234)");
            System.out.println("2. Checking Account (PIN: 4321)");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            if (choice == 3) {
                System.out.println("Thank you for using Datheon ATM!");
                break;
            }

            Account selectedAccount = null;
            if (choice == 1) {
                selectedAccount = savings;
            } else if (choice == 2) {
                selectedAccount = checking;
            } else {
                System.out.println("Invalid choice!");
                continue;
            }

            System.out.print("Enter 4-digit PIN: ");
            int enteredPin = scanner.nextInt();

            try {
                if (selectedAccount.verifyPin(enteredPin)) {
                    boolean session = true;
                    while (session) {
                        System.out.println("\n--- ATM Menu ---");
                        System.out.println("1. Check Balance");
                        System.out.println("2. Deposit Money");
                        System.out.println("3. Withdraw Money");
                        System.out.println("4. View Transaction Log");
                        System.out.println("5. Logout");
                        System.out.print("Choose option: ");
                        int action = scanner.nextInt();

                        switch (action) {
                            case 1:
                                System.out.println("Current Balance: ₹" + selectedAccount.getBalance());
                                break;
                            case 2:
                                System.out.print("Enter deposit amount: ₹");
                                double depAmount = scanner.nextDouble();
                                selectedAccount.deposit(depAmount);
                                break;
                            case 3:
                                System.out.print("Enter withdrawal amount: ₹");
                                double witAmount = scanner.nextDouble();
                                try {
                                    selectedAccount.withdraw(witAmount);
                                } catch (InsufficientFundsException e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 4:
                                System.out.println("\n--- Transaction History ---");
                                for (Transaction t : selectedAccount.getTransactionLog()) {
                                    System.out.println(t);
                                }
                                if (selectedAccount.getTransactionLog().isEmpty()) {
                                    System.out.println("No transactions recorded yet.");
                                }
                                break;
                            case 5:
                                session = false;
                                System.out.println("Logged out successfully.");
                                break;
                            default:
                                System.out.println("Invalid option!");
                        }
                    }
                }
            } catch (InvalidPINException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}