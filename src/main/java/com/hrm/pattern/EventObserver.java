package com.hrm.pattern;

import java.util.ArrayList;
import java.util.List;

// GoF Pattern: OBSERVER
// Сповіщення про події в системі
public class EventObserver {
    
    // Інтерфейс спостерігача
    public interface HrmEventListener {
        void onEvent(HrmEvent event);
    }
    
    // Клас події
    public static class HrmEvent {
        private EventType type;
        private String message;
        private Object data;
        
        public HrmEvent(EventType type, String message, Object data) {
            this.type = type;
            this.message = message;
            this.data = data;
        }
        
        public EventType getType() { return type; }
        public String getMessage() { return message; }
        public Object getData() { return data; }
    }
    
    // Типи подій
    public enum EventType {
        EMPLOYEE_HIRED,
        EMPLOYEE_DISMISSED,
        VACATION_REQUESTED,
        VACATION_APPROVED,
        VACATION_REJECTED,
        ATTENDANCE_MARKED
    }
    
    // Менеджер подій (Subject)
    public static class EventManager {
        private static EventManager instance;
        private List<HrmEventListener> listeners = new ArrayList<>();
        
        private EventManager() {}
        
        public static synchronized EventManager getInstance() {
            if (instance == null) {
                instance = new EventManager();
            }
            return instance;
        }
        
        public void subscribe(HrmEventListener listener) {
            listeners.add(listener);
        }
        
        public void unsubscribe(HrmEventListener listener) {
            listeners.remove(listener);
        }
        
        public void notify(HrmEvent event) {
            for (HrmEventListener listener : listeners) {
                listener.onEvent(event);
            }
        }
    }
    
    // Конкретний спостерігач - логування
    public static class LoggingListener implements HrmEventListener {
        @Override
        public void onEvent(HrmEvent event) {
            System.out.println("[LOG] " + event.getType() + ": " + event.getMessage());
        }
    }
    
    // Конкретний спостерігач - сповіщення
    public static class NotificationListener implements HrmEventListener {
        @Override
        public void onEvent(HrmEvent event) {
            // Відправка сповіщень при певних подіях
            if (event.getType() == EventType.VACATION_APPROVED ||
                event.getType() == EventType.VACATION_REJECTED) {
                System.out.println("[NOTIFICATION] Відправка сповіщення: " + event.getMessage());
            }
        }
    }
}
