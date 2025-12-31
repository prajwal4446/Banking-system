public class BankAccount {

    private int accountNumber;
    private double balance;

    // Constructor
    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Account verification
    public void verifyAccount(int enteredAccountNumber)
            throws AccountMismatchException {

        if (this.accountNumber != enteredAccountNumber) {
            throw new AccountMismatchException(
                "❌ Account number mismatch. Please try again."
            );
        }
    }

    // View balance
    public void viewBalance() {
        System.out.println("💰 Your current balance is ₹" + balance);
    }

    // Withdraw money
    public void withdraw(double amount) throws BankException {

        if (amount <= 0) {
            throw new BankException("❌ Invalid withdrawal amount.");
        }

        if (amount > balance) {
            throw new BankException("❌ Insufficient balance.");
        }

        balance -= amount;
        System.out.println("✅ Withdrawal successful.");
        System.out.println("💰 Remaining balance: ₹" + balance);
    }
}
