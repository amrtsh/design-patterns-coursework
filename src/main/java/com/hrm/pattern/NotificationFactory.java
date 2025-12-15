package com.hrm.pattern;

// GoF Pattern: FACTORY METHOD
// Створення різних типів сповіщень
public class NotificationFactory {
    
    // Інтерфейс сповіщення
    public interface Notification {
        String getType();
        String getMessage();
        void send();
    }
    
    // Email сповіщення
    public static class EmailNotification implements Notification {
        private String message;
        private String recipient;
        
        public EmailNotification(String message, String recipient) {
            this.message = message;
            this.recipient = recipient;
        }
        
        @Override
        public String getType() {
            return "EMAIL";
        }
        
        @Override
        public String getMessage() {
            return message;
        }
        
        @Override
        public void send() {
            System.out.println("Відправка Email на " + recipient + ": " + message);
            // Логіка відправки email
        }
    }
    
    // SMS сповіщення
    public static class SmsNotification implements Notification {
        private String message;
        private String phoneNumber;
        
        public SmsNotification(String message, String phoneNumber) {
            this.message = message;
            this.phoneNumber = phoneNumber;
        }
        
        @Override
        public String getType() {
            return "SMS";
        }
        
        @Override
        public String getMessage() {
            return message;
        }
        
        @Override
        public void send() {
            System.out.println("Відправка SMS на " + phoneNumber + ": " + message);
            // Логіка відправки SMS
        }
    }
    
    // Push сповіщення
    public static class PushNotification implements Notification {
        private String message;
        private String userId;
        
        public PushNotification(String message, String userId) {
            this.message = message;
            this.userId = userId;
        }
        
        @Override
        public String getType() {
            return "PUSH";
        }
        
        @Override
        public String getMessage() {
            return message;
        }
        
        @Override
        public void send() {
            System.out.println("Відправка Push для " + userId + ": " + message);
            // Логіка push-сповіщення
        }
    }
    
    // Factory Method - створення сповіщення
    public static Notification createNotification(NotificationType type, String message, String target) {
        return switch (type) {
            case EMAIL -> new EmailNotification(message, target);
            case SMS -> new SmsNotification(message, target);
            case PUSH -> new PushNotification(message, target);
        };
    }
    
    public enum NotificationType {
        EMAIL, SMS, PUSH
    }
}
