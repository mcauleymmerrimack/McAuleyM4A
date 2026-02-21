package com.example.notification;
/**
 * Concrete implementation of NotificationMedium that sends email messages.
 * 
 * This class provides email-specific behavior for delivering messages.
 *
 * @author Mary McAuley
 * @version 1.0
 * @since week 4 CSC6301
 */
public class EmailService implements NotificationMedium {

    /**
     * Sends an email message.
     *
     * @param message the message to be sent
     */
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}