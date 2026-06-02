package Project4;

// TransferTask.java
public class TransferTask
        implements Runnable {

    private BankAccount sender;
    private BankAccount receiver;
    private double amount;

    public TransferTask(BankAccount sender,
                        BankAccount receiver,
                        double amount) {

        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }

    @Override
    public void run() {

        sender.transfer(receiver, amount);
    }
}
