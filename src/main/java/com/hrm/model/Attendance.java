package com.hrm.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

// Модель обліку робочого часу (присутність)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "attendance")
public class Attendance {
    
    @Id
    private String id;
    
    @DBRef
    private Employee employee;
    
    private LocalDate date;        // Дата
    private LocalTime checkIn;     // Час приходу
    private LocalTime checkOut;    // Час виходу
    
    private AttendanceStatus status;
    
    // Розрахунок відпрацьованих годин
    public double getWorkedHours() {
        if (checkIn != null && checkOut != null) {
            Duration duration = Duration.between(checkIn, checkOut);
            return duration.toMinutes() / 60.0;
        }
        return 0;
    }
    
    public enum AttendanceStatus {
        PRESENT("Присутній"),
        ABSENT("Відсутній"),
        LATE("Запізнився"),
        HALF_DAY("Половина дня");
        
        private final String displayName;
        
        AttendanceStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
}
