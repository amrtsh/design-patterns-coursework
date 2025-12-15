package com.hrm.pattern;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

// GoF Pattern: BUILDER
// Побудова складних звітів крок за кроком
public class ReportBuilder {
    
    // Клас звіту
    public static class Report {
        private String title;
        private LocalDate dateFrom;
        private LocalDate dateTo;
        private String content;
        private Map<String, Object> data;
        private ReportType type;
        
        private Report() {
            this.data = new HashMap<>();
        }
        
        // Getters
        public String getTitle() { return title; }
        public LocalDate getDateFrom() { return dateFrom; }
        public LocalDate getDateTo() { return dateTo; }
        public String getContent() { return content; }
        public Map<String, Object> getData() { return data; }
        public ReportType getType() { return type; }
        
        @Override
        public String toString() {
            return "=== " + title + " ===\n" +
                   "Період: " + dateFrom + " - " + dateTo + "\n" +
                   "Тип: " + type + "\n" +
                   content;
        }
    }
    
    public enum ReportType {
        EMPLOYEES_BY_DEPARTMENT,
        SALARY_EXPENSES,
        VACATIONS_STATISTICS
    }
    
    // Builder для звітів
    public static class Builder {
        private Report report;
        
        public Builder() {
            this.report = new Report();
        }
        
        public Builder setTitle(String title) {
            report.title = title;
            return this;
        }
        
        public Builder setDateRange(LocalDate from, LocalDate to) {
            report.dateFrom = from;
            report.dateTo = to;
            return this;
        }
        
        public Builder setType(ReportType type) {
            report.type = type;
            return this;
        }
        
        public Builder addData(String key, Object value) {
            report.data.put(key, value);
            return this;
        }
        
        public Builder setContent(String content) {
            report.content = content;
            return this;
        }
        
        public Builder appendContent(String content) {
            if (report.content == null) {
                report.content = content;
            } else {
                report.content += "\n" + content;
            }
            return this;
        }
        
        public Report build() {
            // Валідація
            if (report.title == null || report.title.isEmpty()) {
                report.title = "Звіт без назви";
            }
            if (report.dateFrom == null) {
                report.dateFrom = LocalDate.now().minusMonths(1);
            }
            if (report.dateTo == null) {
                report.dateTo = LocalDate.now();
            }
            return report;
        }
    }
    
    // Director для створення типових звітів
    public static class ReportDirector {
        
        public Report createEmployeesByDepartmentReport(Map<String, Long> deptCounts) {
            StringBuilder content = new StringBuilder();
            content.append("Кількість співробітників по відділах:\n");
            
            long total = 0;
            for (Map.Entry<String, Long> entry : deptCounts.entrySet()) {
                content.append("  - ").append(entry.getKey()).append(": ")
                       .append(entry.getValue()).append(" чол.\n");
                total += entry.getValue();
            }
            content.append("Всього: ").append(total).append(" чол.");
            
            return new Builder()
                    .setTitle("Звіт: Співробітники по відділах")
                    .setType(ReportType.EMPLOYEES_BY_DEPARTMENT)
                    .setDateRange(LocalDate.now(), LocalDate.now())
                    .setContent(content.toString())
                    .addData("departmentCounts", deptCounts)
                    .addData("totalEmployees", total)
                    .build();
        }
        
        public Report createSalaryExpensesReport(double totalSalary, int employeeCount) {
            String content = String.format(
                "Загальні витрати на зарплату:\n" +
                "  - Загальна сума: %.2f грн\n" +
                "  - Кількість співробітників: %d\n" +
                "  - Середня зарплата: %.2f грн",
                totalSalary, employeeCount,
                employeeCount > 0 ? totalSalary / employeeCount : 0
            );
            
            return new Builder()
                    .setTitle("Звіт: Витрати на зарплату")
                    .setType(ReportType.SALARY_EXPENSES)
                    .setDateRange(LocalDate.now().withDayOfMonth(1), LocalDate.now())
                    .setContent(content)
                    .addData("totalSalary", totalSalary)
                    .addData("employeeCount", employeeCount)
                    .build();
        }
        
        public Report createVacationStatisticsReport(long vacations, long sickLeaves, long businessTrips) {
            String content = String.format(
                "Статистика відпусток та відряджень:\n" +
                "  - Відпусток: %d\n" +
                "  - Лікарняних: %d\n" +
                "  - Відряджень: %d\n" +
                "Всього: %d",
                vacations, sickLeaves, businessTrips,
                vacations + sickLeaves + businessTrips
            );
            
            return new Builder()
                    .setTitle("Звіт: Аналітика відпусток")
                    .setType(ReportType.VACATIONS_STATISTICS)
                    .setContent(content)
                    .addData("vacations", vacations)
                    .addData("sickLeaves", sickLeaves)
                    .addData("businessTrips", businessTrips)
                    .build();
        }
    }
}
