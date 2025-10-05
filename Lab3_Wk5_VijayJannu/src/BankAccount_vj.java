public class BankAccount_vj {
    private final long accountNumber;
    protected double balance;

    public BankAccount_vj(long accountNumber, double initialBalance) {
        if (accountNumber <= 0) throw new IllegalArgumentException("Account number must be positive.");
        if (initialBalance < 0) throw new IllegalArgumentException("Initial balance cannot be negative.");
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed: amount must be > 0.");
            return;
        }
        balance += amount;
        System.out.println("Deposited $" + String.format("%.2f", amount) + " into account " + accountNumber + ".");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw failed: amount must be > 0.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdraw failed: insufficient funds. Current balance $" + String.format("%.2f", balance));
            return;
        }
        balance -= amount;
        System.out.println("Withdrew $" + String.format("%.2f", amount) + " from account " + accountNumber + ".");
    }

    public double getBalance() {
        return balance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return "BankAccount #" + accountNumber + " balance=$" + String.format("%.2f", balance);
    }
}