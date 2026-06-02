package Project4;

// BankAccount.java
public class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(int accountNumber,
                       String accountHolder,
                       double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    // Synchronized Deposit
    public synchronized void deposit(double amount) {

        balance += amount;

        System.out.println(
                Thread.currentThread().getName()
                        + " deposited $" + amount +
                        " into Account "
                        + accountNumber +
                        " | New Balance: $" + balance
        );
    }

    // Synchronized Withdraw
    public synchronized void withdraw(double amount) {

        if (amount > balance) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " insufficient balance in Account "
                            + accountNumber
            );

            return;
        }

        balance -= amount;

        System.out.println(
                Thread.currentThread().getName()
                        + " withdrew $" + amount +
                        " from Account "
                        + accountNumber +
                        " | New Balance: $" + balance
        );
    }

    // Transfer Method
    public void transfer(BankAccount target,
                         double amount) {

        synchronized (this) {

            synchronized (target) {

                if (amount > balance) {

                    System.out.println(
                            Thread.currentThread().getName()
                                    + " transfer failed due to insufficient funds."
                    );

                    return;
                }

                this.balance -= amount;
                target.balance += amount;

                System.out.println(
                        Thread.currentThread().getName()
                                + " transferred $" + amount +
                                " from Account "
                                + accountNumber +
                                " to Account "
                                + target.accountNumber
                );

                System.out.println(
                        "Sender Balance: $" + this.balance
                );

                System.out.println(
                        "Receiver Balance: $" + target.balance
                );
            }
        }
    }

    public synchronized double getBalance() {
        return balance;
    }
}