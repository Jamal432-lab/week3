package project5;

// DailyReminderTask.java
import java.util.concurrent.TimeUnit;

public class DailyReminderTask implements Runnable {

    private EmailTask emailTask;

    public DailyReminderTask(EmailTask emailTask) {
        this.emailTask = emailTask;
    }

    @Override
    public void run() {

        System.out.println(
                "\n[DAILY REMINDER TRIGGERED]"
        );

        emailTask.send();
    }
}
