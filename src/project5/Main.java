package project5;

// Main.java
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(3);

        // Email tasks
        EmailTask dailyEmail =
                new EmailTask(
                        "JamalAkinsemoyyin@gmail.com",
                        "Daily reminder: Check your dashboard"
                );

        EmailTask delayedEmail =
                new EmailTask(
                        "user@gmail.com",
                        "Your report is ready!"
                );

        EmailTask recurringEmail =
                new EmailTask(
                        "user@gmail.com",
                        "Weekly newsletter update"
                );

        // 1. Daily Reminder (simulated every 5 seconds)
        scheduler.scheduleAtFixedRate(
                new DailyReminderTask(dailyEmail),
                0,
                5,
                TimeUnit.SECONDS
        );

        // 2. Delayed Notification (after 10 seconds)
        scheduler.schedule(
                new DelayedNotificationTask(delayedEmail),
                10,
                TimeUnit.SECONDS
        );

        // 3. Recurring Task (every 7 seconds)
        scheduler.scheduleAtFixedRate(
                new RecurringNotificationTask(recurringEmail),
                2,
                7,
                TimeUnit.SECONDS
        );

        // Let system run for demo
        try {

            Thread.sleep(30000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        scheduler.shutdown();

        System.out.println(
                "\nScheduler stopped."
        );
    }
}
