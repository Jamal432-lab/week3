package Project4;
// Main.java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        // Create Accounts
        BankAccount account1 =
                new BankAccount(
                        1001,
                        "Jamal",
                        5000
                );

        BankAccount account2 =
                new BankAccount(
                        1002,
                        "David",
                        3000
                );

        // Thread Pool
        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        // Multiple Concurrent Operations

        // Deposits
        executor.execute(
                new DepositTask(
                        account1,
                        1000
                )
        );

        executor.execute(
                new DepositTask(
                        account2,
                        500
                )
        );

        // Withdrawals
        executor.execute(
                new WithdrawTask(
                        account1,
                        700
                )
        );

        executor.execute(
                new WithdrawTask(
                        account2,
                        1200
                )
        );

        // Transfers
        executor.execute(
                new TransferTask(
                        account1,
                        account2,
                        1500
                )
        );

        executor.execute(
                new TransferTask(
                        account2,
                        account1,
                        400
                )
        );

        // Shutdown Executor
        executor.shutdown();

        // Final Balances
        while (!executor.isTerminated()) {
            // Wait for threads
        }

        System.out.println(
                "\n===== FINAL BALANCES ====="
        );

        System.out.println(
                account1.getAccountHolder()
                        + ": $"
                        + account1.getBalance()
        );

        System.out.println(
                account2.getAccountHolder()
                        + ": $"
                        + account2.getBalance()
        );
    }
}

