package project5;

// RecurringNotificationTask.java
public class RecurringNotificationTask implements Runnable {

    private EmailTask emailTask;
    private int count;

    public RecurringNotificationTask(EmailTask emailTask) {
        this.emailTask = emailTask;
        this.count = 0;
    }

    @Override
    public void run() {

        count++;

        System.out.println(
                "\n[RECURRING NOTIFICATION #" + count + "]"
        );

        emailTask.send();

        if (count >= 3) {

            System.out.println(
                    "Recurring task completed (stopping after 3 runs)."
            );
        }
    }
}