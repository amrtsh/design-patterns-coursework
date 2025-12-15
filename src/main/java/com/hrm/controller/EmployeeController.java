package com.hrm.controller;

import com.hrm.model.Employee;
import com.hrm.service.EmployeeService;
import com.hrm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

// Контролер для управління співробітниками
@Controller
@RequestMapping("/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private DepartmentService departmentService;
    
    // Список всіх співробітників
    @GetMapping
    public String list(Model model) {
        List<Employee> employees = employeeService.findAll();
        model.addAttribute("employees", employees);
        return "employee/list";
    }
    
    // Форма створення нового співробітника
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("statuses", Employee.EmployeeStatus.values());
        return "employee/form";
    }
    
    // Форма редагування співробітника
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        employeeService.findById(id).ifPresent(employee -> {
            model.addAttribute("employee", employee);
        });
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("statuses", Employee.EmployeeStatus.values());
        return "employee/form";
    }
    
    // Збереження співробітника
    @PostMapping("/save")
    public String save(@ModelAttribute Employee employee, 
                       @RequestParam(required = false) String departmentId,
                       RedirectAttributes redirectAttributes) {
        
        if (departmentId != null && !departmentId.isEmpty()) {
            departmentService.findById(departmentId).ifPresent(employee::setDepartment);
        }
        
        employeeService.save(employee);
        redirectAttributes.addFlashAttribute("message", "Співробітника збережено успішно!");
        return "redirect:/employees";
    }
    
    // Видалення співробітника
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        employeeService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Співробітника видалено!");
        return "redirect:/employees";
    }
    
    // Перегляд деталей співробітника
    @GetMapping("/view/{id}")
    public String view(@PathVariable String id, Model model) {
        employeeService.findById(id).ifPresent(employee -> {
            model.addAttribute("employee", employee);
        });
        return "employee/view";
    }
}
