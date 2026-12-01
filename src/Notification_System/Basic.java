package Notification_System;
//Concrete Component
public class Basic extends Notification {
    private String history ="";

    @Override
    public void send(String message) {
        history += "Notification Sent: " + message + "\n";
        //System.out.println("Notification Sent: "+ message);
    }

    @Override
    public String getHistory() {
        return history;
    }

    @Override
    public void addHistory(String message) {
        history += (message + "\n");
    }
}
