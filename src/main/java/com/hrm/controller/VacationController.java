package com.hrm.controller;

import com.hrm.model.Vacation;
import com.hrm.service.VacationService;
import com.hrm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Контролер для управління відпустками
@Controller
@RequestMapping("/vacations")
public class VacationController {
    
    @Autowired
    private VacationService vacationService;
    
    @Autowired
    private EmployeeService employeeService;
    
    // Список всіх заявок на відпустку
    @GetMapping
    public String list(Model model) {
        model.addAttribute("vacations", vacationService.findAll());
        return "vacation/list";
    }
    
    // Заявки, що очікують розгляду
    @GetMapping("/pending")
    public String pending(Model model) {
        model.addAttribute("vacations", vacationService.findPending());
        return "vacation/pending";
    }
    
    // Форма створення заявки на відпустку
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("vacation", new Vacation());
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("types", Vacation.VacationType.values());
        return "vacation/form";
    }
    
    // Збереження заявки
    @PostMapping("/save")
    public String save(@ModelAttribute Vacation vacation,
                       @RequestParam String employeeId,
                       RedirectAttributes redirectAttributes) {
        
        employeeService.findById(employeeId).ifPresent(vacation::setEmployee);
        vacationService.save(vacation);
        redirectAttributes.addFlashAttribute("message", "Заявку створено успішно!");
        return "redirect:/vacations";
    }
    
    // Затвердження заявки
    @GetMapping("/approve/{id}")
    public String approve(@PathVariable String id, RedirectAttributes redirectAttributes) {
        vacationService.approve(id);
        redirectAttributes.addFlashAttribute("message", "Заявку затверджено!");
        return "redirect:/vacations/pending";
    }
    
    // Відхилення заявки
    @GetMapping("/reject/{id}")
    public String reject(@PathVariable String id, RedirectAttributes redirectAttributes) {
        vacationService.reject(id);
        redirectAttributes.addFlashAttribute("message", "Заявку відхилено!");
        return "redirect:/vacations/pending";
    }
    
    // Видалення заявки
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        vacationService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Заявку видалено!");
        return "redirect:/vacations";
    }
}
