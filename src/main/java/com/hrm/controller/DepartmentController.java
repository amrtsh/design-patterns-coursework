package com.hrm.controller;

import com.hrm.model.Department;
import com.hrm.service.DepartmentService;
import com.hrm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Контролер для управління відділами
@Controller
@RequestMapping("/departments")
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private EmployeeService employeeService;
    
    // Список всіх відділів
    @GetMapping
    public String list(Model model) {
        model.addAttribute("departments", departmentService.findAll());
        return "department/list";
    }
    
    // Форма створення відділу
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("department", new Department());
        return "department/form";
    }
    
    // Форма редагування відділу
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        departmentService.findById(id).ifPresent(dept -> {
            model.addAttribute("department", dept);
        });
        return "department/form";
    }
    
    // Збереження відділу
    @PostMapping("/save")
    public String save(@ModelAttribute Department department, 
                       RedirectAttributes redirectAttributes) {
        departmentService.save(department);
        redirectAttributes.addFlashAttribute("message", "Відділ збережено успішно!");
        return "redirect:/departments";
    }
    
    // Видалення відділу
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        // Перевірка чи є співробітники у відділі
        long count = employeeService.countByDepartmentId(id);
        if (count > 0) {
            redirectAttributes.addFlashAttribute("error", 
                "Неможливо видалити відділ, в ньому є " + count + " співробітників!");
            return "redirect:/departments";
        }
        
        departmentService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Відділ видалено!");
        return "redirect:/departments";
    }
    
    // Перегляд відділу та його співробітників
    @GetMapping("/view/{id}")
    public String view(@PathVariable String id, Model model) {
        departmentService.findById(id).ifPresent(dept -> {
            model.addAttribute("department", dept);
            model.addAttribute("employees", employeeService.findByDepartmentId(id));
        });
        return "department/view";
    }
}
