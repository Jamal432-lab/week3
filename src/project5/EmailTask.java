package project5;

// EmailTask.java
public class EmailTask {

    private String recipient;
    private String message;

    public EmailTask(String recipient,
                     String message) {

        this.recipient = recipient;
        this.message = message;
    }

    public void send() {

        System.out.println(
                "\n[SENDING EMAIL]"
        );

        System.out.println(
                "To: " + recipient
        );

        System.out.println(
                "Message: " + message
        );

        System.out.println(
                "Status: SENT at "
                        + java.time.LocalTime.now()
        );
    }
}
