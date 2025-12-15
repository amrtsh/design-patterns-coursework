package com.hrm.controller;

import com.hrm.service.EmployeeService;
import com.hrm.service.DepartmentService;
import com.hrm.service.VacationService;
import com.hrm.model.Vacation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// Головний контролер
@Controller
public class HomeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private VacationService vacationService;
    
    @GetMapping("/")
    public String home(Model model) {
        // Статистика для дашборду
        model.addAttribute("employeeCount", employeeService.count());
        model.addAttribute("departmentCount", departmentService.findAll().size());
        model.addAttribute("pendingVacations", vacationService.findPending().size());
        model.addAttribute("totalSalary", employeeService.getTotalSalary());
        
        return "index";
    }
}
