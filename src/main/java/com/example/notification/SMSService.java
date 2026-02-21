package com.example.notification;
/**
 * Concrete implementation of NotificationMedium that sends SMS messages.
 * 
 * This class provides SMS-specific behavior for delivering messages.
 *
 * @author Mary McAuley
 * @version 1.0
 * @since week 4 CSC6301
 */
public class SMSService implements NotificationMedium {

    /**
     * Sends an SMS message.
     *
     * @param message the message to be sent
     */
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}