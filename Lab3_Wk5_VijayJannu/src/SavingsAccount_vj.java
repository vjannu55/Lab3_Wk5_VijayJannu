public class SavingsAccount_vj extends BankAccount_vj {
    private static final double MIN_BALANCE = 50.0;

    public SavingsAccount_vj(long accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw failed: amount must be > 0.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdraw failed: insufficient funds. Current balance $" + String.format("%.2f", balance));
            return;
        }
        double projected = balance - amount;
        if (projected < MIN_BALANCE) {
            System.out.println("Withdraw prevented: this withdrawal would leave the account below $" +
                String.format("%.2f", MIN_BALANCE) + ". Current balance $" + String.format("%.2f", balance));
            return;
        }
        balance -= amount;
        System.out.println("Withdrew $" + String.format("%.2f", amount) + " from savings account " + getAccountNumber() + ".");
    }
}