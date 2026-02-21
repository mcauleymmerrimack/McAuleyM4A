package com.example.notification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlertSystemTest {

    @Test
    void testMessageLogging() {
        AlertSystem system = new AlertSystem();
        system.setMedium(new EmailService());
        system.notifyUser("Test Message");

        assertEquals(1, system.getMessageLog().size());
        assertEquals("Test Message", system.getMessageLog().get(0));
    }
}