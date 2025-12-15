package com.hrm.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import java.time.LocalDate;
import java.time.LocalDateTime;

// Модель співробітника
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "employees")
public class Employee {
    
    @Id
    private String id;
    
    private String firstName;      // Ім'я
    private String lastName;       // Прізвище
    private String middleName;     // По батькові
    private String email;
    private String phone;
    private String position;       // Посада
    private Double salary;         // Зарплата
    
    @DBRef
    private Department department;
    
    private LocalDate hireDate;    // Дата прийому на роботу
    private LocalDate birthDate;   // Дата народження
    
    private EmployeeStatus status; // Статус співробітника
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Отримання повного ПІБ
    public String getFullName() {
        return lastName + " " + firstName + " " + (middleName != null ? middleName : "");
    }
    
    public enum EmployeeStatus {
        ACTIVE("Активний"),
        ON_VACATION("У відпустці"),
        ON_SICK_LEAVE("На лікарняному"),
        ON_BUSINESS_TRIP("У відрядженні"),
        DISMISSED("Звільнений");
        
        private final String displayName;
        
        EmployeeStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
}
