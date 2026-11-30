package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q8. Method Overriding – Notification – Easy
 *
 * Problem:
 * Create a Notification base class with send(). Override it in
 * EmailNotification and SMSNotification to print the appropriate
 * message. Invoke send() using a base-class reference.
 *
 * Input:
 * Type E or S; recipient
 *
 * Expected Output:
 * Notification message
 *
 * Test Case 1:
 * Input:
 * E user@example.com
 *
 * Output:
 * Email sent to user@example.com
 *
 * Test Case 2:
 * Input:
 * S 9876543210
 *
 * Output:
 * SMS sent to 9876543210
 */

import java.util.Scanner;

class Notification {
    protected final String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    public void send() {
        System.out.println("Notification sent to " + recipient);
    }
}

class EmailNotification extends Notification {
    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send() {
        System.out.println("Email sent to " + recipient);
    }
}

class SMSNotification extends Notification {
    SMSNotification(String recipient) {
        super(recipient);
    }

    @Override
    public void send() {
        System.out.println("SMS sent to " + recipient);
    }
}

public class NotificationOverriding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        String recipient = sc.next();
        Notification notification = type.equals("E")
                ? new EmailNotification(recipient)
                : new SMSNotification(recipient);
        notification.send();
        sc.close();
    }
}
