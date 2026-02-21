Project purpose:
The Alert System is a Java application which allows messages to be sent through different communication channels by following composition principles.

There is a common NotificationMedium interface.
There are multiple notification services:
EmailService
SMSService

Notification mediums can be switched at runtime via setMedium().
There is a session-based message log.

This program follows the Open/Closed principle (open for extension, closed for modification).

Prerequisites:
Before running this project, ensure you have Windows, macOS, Linux, or any OS that supports Java.
Java: JDK 17 or higher.
Maven 3.8+
Hardware requirements: at least 2GB RAM, any modern CPU, no special hardware required.

Quick Start:
Clone the repository:
git clone <your-repo-url>
cd McAuleyM4A
Build the project:
mvn clean install
Compile Java source files and execute AlertSystem:
mvn exec:java
Expected output:
Email sent: Test email message.
SMS sent: Test SMS message.

Message Log:
- Test email message.
- Test SMS message.
Unit tests are located in src/test/java/com/example/notification/AlertSystemTest.java
Test with:
mvn test
Expected output:
Tests run: X, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS

This project is licensed under the MIT License - see LICENSE file for details.