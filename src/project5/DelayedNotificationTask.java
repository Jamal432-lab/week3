package project5;

// DelayedNotificationTask.java
import java.util.concurrent.TimeUnit;

public class DelayedNotificationTask implements Runnable {

    private EmailTask emailTask;

    public DelayedNotificationTask(EmailTask emailTask) {
        this.emailTask = emailTask;
    }

    @Override
    public void run() {

        System.out.println(
                "\n[DELAYED NOTIFICATION]"
        );

        emailTask.send();
    }
}