package com.example.notification;
/**
 * Represents a generic medium to deliver notifications.
 * Implementations specify how the message is actually sent.
 *
 * This interface supports composition rather than inheritance by
 * allowing for notification behavior to be changed at runtime.
 *
 * @author Mary McAuley
 * @version 1.0
 * @since week 4 CSC6301
 */
public interface NotificationMedium {

    /**
     * Sends a notification message.
     *
     * @param message the message to be sent
     */
    void send(String message);
}