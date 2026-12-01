package Notification_System;

public class Email extends NotificationDecorator {
    public Email(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        if (enabled == true) {
            notif.addHistory("Email: " + message);
            System.out.println("Email: " + message);
        }
    }
}
