package Notification_System;
//Component
public abstract class Notification {

    public abstract void send(String message);

    public abstract String getHistory();

    public abstract void addHistory(String message);
}
