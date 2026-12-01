package Notification_System;

public class SMS extends NotificationDecorator {

    public SMS(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        if (enabled == true) {
            notif.addHistory("SMS: " + message);
            System.out.println("SMS: " + message);
        }
    }
}
