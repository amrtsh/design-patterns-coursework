package com.hrm.pattern;

// GoF Pattern: SINGLETON
// Забезпечує єдиний екземпляр конфігурації додатку
public class AppConfig {
    
    private static volatile AppConfig instance;
    
    private String companyName;
    private int workingHoursPerDay;
    private int vacationDaysPerYear;
    private double taxRate;
    
    // Приватний конструктор
    private AppConfig() {
        // Значення за замовчуванням
        this.companyName = "HRM Company";
        this.workingHoursPerDay = 8;
        this.vacationDaysPerYear = 24;
        this.taxRate = 0.195; // 19.5%
    }
    
    // Отримання єдиного екземпляру (Thread-safe)
    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }
    
    // Getters and Setters
    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public int getWorkingHoursPerDay() {
        return workingHoursPerDay;
    }
    
    public void setWorkingHoursPerDay(int workingHoursPerDay) {
        this.workingHoursPerDay = workingHoursPerDay;
    }
    
    public int getVacationDaysPerYear() {
        return vacationDaysPerYear;
    }
    
    public void setVacationDaysPerYear(int vacationDaysPerYear) {
        this.vacationDaysPerYear = vacationDaysPerYear;
    }
    
    public double getTaxRate() {
        return taxRate;
    }
    
    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }
}
