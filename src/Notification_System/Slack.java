package Notification_System;

public class Slack  extends NotificationDecorator{

    public Slack(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        if (enabled == true) {
            notif.addHistory("Slack: " + message);
            System.out.println("Slack: " + message);
        }
    }
}
