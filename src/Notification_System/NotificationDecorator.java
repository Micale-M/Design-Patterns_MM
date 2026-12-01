package Notification_System;
//Decorator
public abstract class NotificationDecorator extends Notification {

    protected Notification notif;
    protected boolean enabled = true;

    public NotificationDecorator(Notification notification){
        this.notif = notification;
    }

    public void enable() {
        this.enabled = true;
    }

    public void disable() {
        this.enabled = false;
    }

    @Override
    public void send(String message){
        notif.send(message);
    }

    @Override
    public String getHistory(){
        return notif.getHistory();
    }

    @Override
    public void addHistory(String message) {
        notif.addHistory(message);
    }
}
