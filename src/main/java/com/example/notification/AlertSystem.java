package com.example.notification;
import java.util.ArrayList;
import java.util.List;

/**
 * Central alert system that delegates message delivery
 * to a configurable NotificationMedium.
 *
 * Demonstrates composition rather than inheritance by allowing
 * notification behaviorto be changed without modifying core logic.
 *
 * @author Mary McAuley
 * @version 1.0
 * @since week 4 CSC6301
 */
public class AlertSystem {

    //Private field that holds current notification medium.
    private NotificationMedium medium;
    //Keeps log of all messages sent. Private and final so list reference doesn't change.
    private final List<String> messageLog;

    /**
     * Constructs an AlertSystem with no initial set notification medium.
     */
    public AlertSystem() {
        this.messageLog = new ArrayList<>();
    }

    /**
     * Sets or replaces the notification medium at program runtime.
     *
     * @param medium the NotificationMedium to use
     */
    public void setMedium(NotificationMedium medium) {
        this.medium = medium;
    }

    /**
     * Sends a notification using the current notification medium.
     * Logs the messages sent during the session.
     *
     * @param message the message to notify the user with
     */
    public void notifyUser(String message) {
        if (medium == null) {
            System.out.println("No notification medium configured.");
            return;
        }

        medium.send(message);
        messageLog.add(message);
    }

    /**
     * Returns the log of all sent messages during the session.
     *
     * @return a list of sent messages
     */
    public List<String> getMessageLog() {
        return messageLog;
    }

    /**
     * Command line interface point for testing the notification system.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        AlertSystem alertSystem = new AlertSystem();

        //Use email.
        alertSystem.setMedium(new EmailService());
        alertSystem.notifyUser("Test email message.");

        //Swap to SMS at runtime.
        alertSystem.setMedium(new SMSService());
        alertSystem.notifyUser("Test SMS message.");

        //Display session log.
        System.out.println("\nMessage Log:");
        for (String logEntry : alertSystem.getMessageLog()) {
            System.out.println("- " + logEntry);
        }
    }
}

