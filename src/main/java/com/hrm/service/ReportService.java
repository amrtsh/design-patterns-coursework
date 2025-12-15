package com.hrm.service;

import com.hrm.model.Department;
import com.hrm.model.Vacation;
import com.hrm.pattern.ReportBuilder;
import com.hrm.pattern.ReportBuilder.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Сервіс для генерації звітів
// Використовує GoF Pattern: Builder
@Service
public class ReportService {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private VacationService vacationService;
    
    private final ReportDirector reportDirector = new ReportDirector();
    
    // Звіт: Кількість співробітників за відділами
    public Report generateEmployeesByDepartmentReport() {
        List<Department> departments = departmentService.findAll();
        Map<String, Long> deptCounts = new HashMap<>();
        
        for (Department dept : departments) {
            long count = employeeService.countByDepartmentId(dept.getId());
            deptCounts.put(dept.getName(), count);
        }
        
        return reportDirector.createEmployeesByDepartmentReport(deptCounts);
    }
    
    // Звіт: Витрати на зарплати
    public Report generateSalaryExpensesReport() {
        double totalSalary = employeeService.getTotalSalary();
        int employeeCount = (int) employeeService.count();
        
        return reportDirector.createSalaryExpensesReport(totalSalary, employeeCount);
    }
    
    // Звіт: Аналітика по відпустках і лікарняних
    public Report generateVacationStatisticsReport(LocalDate from, LocalDate to) {
        long vacations = vacationService.countVacations(from, to);
        long sickLeaves = vacationService.countSickLeaves(from, to);
        long businessTrips = vacationService.countBusinessTrips(from, to);
        
        return reportDirector.createVacationStatisticsReport(vacations, sickLeaves, businessTrips);
    }
    
    // Власний звіт за допомогою Builder
    public Report generateCustomReport(String title, String content) {
        return new ReportBuilder.Builder()
                .setTitle(title)
                .setDateRange(LocalDate.now().minusMonths(1), LocalDate.now())
                .setContent(content)
                .build();
    }
}
