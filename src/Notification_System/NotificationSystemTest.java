package Notification_System;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationSystemTest {

    @Test
    void basic(){
        Notification notif = new Basic();
        notif.send("Heya");
        assertTrue(notif.getHistory().contains("Notification"));
    }

    @Test
    void sms(){
        Notification notif = new SMS(new Basic());
        notif.send("Heya");
        assertTrue(notif.getHistory().contains("SMS"));
    }

    @Test
    void email(){
        Notification notif = new Email(new Basic());
        notif.send("Heya");
        assertTrue(notif.getHistory().contains("Email"));
    }

    @Test
    void slack(){
        Notification notif = new Slack(new Basic());
        notif.send("Heya");
        assertTrue(notif.getHistory().contains("Slack"));
    }

    @Test
    void multipleChannels(){
        Notification notif = new Slack(new SMS(new Email(new Basic())));

        notif.send("Test");
        assertTrue(notif.getHistory().contains("Notification"));
        assertTrue(notif.getHistory().contains("Email"));
        assertTrue(notif.getHistory().contains("SMS"));
        assertTrue(notif.getHistory().contains("Slack"));
    }

    @Test
    void customizePreferences(){
        Basic basic = new Basic();
        Email email = new Email(basic);
        SMS sms = new SMS(email);
        Slack slack = new Slack(sms);

        sms.disable();
        email.disable();
        slack.send("test");
        String before = slack.getHistory();

        sms.enable();
        slack.disable();
        slack.send("test");
        String after = slack.getHistory();

        String newStuff = after.substring(before.length());
        assertTrue(newStuff.contains("Notification"));
        assertTrue(newStuff.contains("SMS"));
        assertFalse(newStuff.contains("Slack"));
        assertFalse(newStuff.contains("Email"));
    }
}