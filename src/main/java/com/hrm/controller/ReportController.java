package com.hrm.controller;

import com.hrm.service.ReportService;
import com.hrm.pattern.ReportBuilder.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

// Контролер для звітів
// Демонструє використання Builder патерну
@Controller
@RequestMapping("/reports")
public class ReportController {
    
    @Autowired
    private ReportService reportService;
    
    // Головна сторінка звітів
    @GetMapping
    public String index(Model model) {
        return "report/index";
    }
    
    // Звіт: Співробітники по відділах
    @GetMapping("/employees-by-department")
    public String employeesByDepartment(Model model) {
        Report report = reportService.generateEmployeesByDepartmentReport();
        model.addAttribute("report", report);
        return "report/view";
    }
    
    // Звіт: Витрати на зарплату
    @GetMapping("/salary-expenses")
    public String salaryExpenses(Model model) {
        Report report = reportService.generateSalaryExpensesReport();
        model.addAttribute("report", report);
        return "report/view";
    }
    
    // Звіт: Аналітика відпусток
    @GetMapping("/vacation-statistics")
    public String vacationStatistics(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            Model model) {
        
        if (from == null) from = LocalDate.now().minusMonths(1);
        if (to == null) to = LocalDate.now();
        
        Report report = reportService.generateVacationStatisticsReport(from, to);
        model.addAttribute("report", report);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "report/view";
    }
}
