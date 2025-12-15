package com.hrm.controller;

import com.hrm.model.Attendance;
import com.hrm.model.Employee;
import com.hrm.service.AttendanceService;
import com.hrm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

// Контролер для обліку робочого часу
@Controller
@RequestMapping("/attendance")
public class AttendanceController {
    
    @Autowired
    private AttendanceService attendanceService;
    
    @Autowired
    private EmployeeService employeeService;
    
    // Відвідуваність за сьогодні
    @GetMapping
    public String today(Model model) {
        model.addAttribute("attendances", attendanceService.findByDate(LocalDate.now()));
        model.addAttribute("date", LocalDate.now());
        model.addAttribute("employees", employeeService.findAll());
        return "attendance/list";
    }
    
    // Відвідуваність за обрану дату
    @GetMapping("/date/{date}")
    public String byDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, 
                         Model model) {
        model.addAttribute("attendances", attendanceService.findByDate(date));
        model.addAttribute("date", date);
        model.addAttribute("employees", employeeService.findAll());
        return "attendance/list";
    }
    
    // Відмітка про прихід
    @PostMapping("/checkin")
    public String checkIn(@RequestParam String employeeId, RedirectAttributes redirectAttributes) {
        employeeService.findById(employeeId).ifPresent(employee -> {
            attendanceService.checkIn(employee);
            redirectAttributes.addFlashAttribute("message", 
                "Check-in зафіксовано для " + employee.getFullName());
        });
        return "redirect:/attendance";
    }
    
    // Відмітка про вихід
    @PostMapping("/checkout")
    public String checkOut(@RequestParam String employeeId, RedirectAttributes redirectAttributes) {
        employeeService.findById(employeeId).ifPresent(employee -> {
            attendanceService.checkOut(employee);
            redirectAttributes.addFlashAttribute("message", 
                "Check-out зафіксовано для " + employee.getFullName());
        });
        return "redirect:/attendance";
    }
    
    // Ручне додавання запису
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("statuses", Attendance.AttendanceStatus.values());
        return "attendance/form";
    }
    
    // Збереження запису
    @PostMapping("/save")
    public String save(@ModelAttribute Attendance attendance,
                       @RequestParam String employeeId,
                       RedirectAttributes redirectAttributes) {
        
        employeeService.findById(employeeId).ifPresent(attendance::setEmployee);
        attendanceService.save(attendance);
        redirectAttributes.addFlashAttribute("message", "Запис збережено!");
        return "redirect:/attendance";
    }
    
    // Видалення запису
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        attendanceService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Запис видалено!");
        return "redirect:/attendance";
    }
}
