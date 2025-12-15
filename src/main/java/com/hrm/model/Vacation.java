package com.hrm.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

// Модель відпустки/лікарняного/відрядження
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "vacations")
public class Vacation {
    
    @Id
    private String id;
    
    @DBRef
    private Employee employee;
    
    private VacationType type;     // Тип: відпустка, лікарняний, відрядження
    private LocalDate startDate;   // Дата початку
    private LocalDate endDate;     // Дата закінчення
    private String reason;         // Причина/коментар
    
    private VacationStatus status; // Статус заявки
    
    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
    
    // Розрахунок кількості днів
    public long getDaysCount() {
        if (startDate != null && endDate != null) {
            return ChronoUnit.DAYS.between(startDate, endDate) + 1;
        }
        return 0;
    }
    
    public enum VacationType {
        VACATION("Відпустка"),
        SICK_LEAVE("Лікарняний"),
        BUSINESS_TRIP("Відрядження"),
        UNPAID_LEAVE("Відпустка без збереження зарплати");
        
        private final String displayName;
        
        VacationType(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public enum VacationStatus {
        PENDING("Очікує розгляду"),
        APPROVED("Затверджено"),
        REJECTED("Відхилено"),
        CANCELLED("Скасовано");
        
        private final String displayName;
        
        VacationStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
}
