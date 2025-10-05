import java.util.Scanner;

public class DriverMainClass_vj {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Lab3 Week5 Demo ===");
            System.out.println("Enter account number and initial balance for three accounts.");
            System.out.println();

            // Account 1 - regular BankAccount
            System.out.print("Account1 - Enter account number (long): ");
            long a1No = scanner.nextLong();
            System.out.print("Account1 - Enter initial balance: ");
            double a1Bal = scanner.nextDouble();
            BankAccount_vj account1 = new BankAccount_vj(a1No, a1Bal);
            System.out.println("  Created: " + account1 + "\n");

            // Account 2 - SavingsAccount
            System.out.print("Account2 - Enter account number (long): ");
            long a2No = scanner.nextLong();
            System.out.print("Account2 - Enter initial balance: ");
            double a2Bal = scanner.nextDouble();
            SavingsAccount_vj account2 = new SavingsAccount_vj(a2No, a2Bal);
            System.out.println("  Created: " + account2 + "\n");

            // Account 3 - SavingsAccount
            System.out.print("Account3 - Enter account number (long): ");
            long a3No = scanner.nextLong();
            System.out.print("Account3 - Enter initial balance: ");
            double a3Bal = scanner.nextDouble();
            SavingsAccount_vj account3 = new SavingsAccount_vj(a3No, a3Bal);
            System.out.println("  Created: " + account3 + "\n");

            // Run 1: deposit $1000 into account1
            System.out.println("=== Run 1: Deposit $1000 into Account1 ===");
            System.out.println("Before: " + account1);
            account1.deposit(1000.0);
            System.out.println("After : " + account1 + "\n");

            // Run 2: withdraw $600 from account2
            System.out.println("=== Run 2: Withdraw $600 from Account2 ===");
            System.out.println("Before: " + account2);
            account2.withdraw(600.0);
            System.out.println("After : " + account2 + "\n");

            // Run 3: withdraw $2500 from account3
            System.out.println("=== Run 3: Withdraw $2500 from Account3 ===");
            System.out.println("Before: " + account3);
            account3.withdraw(2500.0);
            System.out.println("After : " + account3 + "\n");

            System.out.println("Demo finished.");

        } catch (IllegalArgumentException iae) {
            System.err.println("Error creating account: " + iae.getMessage());
        } catch (java.util.InputMismatchException ime) {
            System.err.println("Invalid input type. Please run again and enter numeric values.");
        } finally {
            scanner.close();
        }
    }
}