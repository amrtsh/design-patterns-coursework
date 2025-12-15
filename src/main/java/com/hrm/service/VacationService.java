package com.hrm.service;

import com.hrm.model.Vacation;
import com.hrm.model.Employee;
import com.hrm.repository.VacationRepository;
import com.hrm.pattern.EventObserver.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Сервіс для роботи з відпустками
@Service
public class VacationService {
    
    @Autowired
    private VacationRepository vacationRepository;
    
    @Autowired
    private EmployeeService employeeService;
    
    public List<Vacation> findAll() {
        return vacationRepository.findAll();
    }
    
    public Optional<Vacation> findById(String id) {
        return vacationRepository.findById(id);
    }
    
    public List<Vacation> findByEmployeeId(String employeeId) {
        return vacationRepository.findByEmployeeId(employeeId);
    }
    
    public List<Vacation> findByStatus(Vacation.VacationStatus status) {
        return vacationRepository.findByStatus(status);
    }
    
    public List<Vacation> findPending() {
        return vacationRepository.findByStatus(Vacation.VacationStatus.PENDING);
    }
    
    public Vacation save(Vacation vacation) {
        if (vacation.getCreatedAt() == null) {
            vacation.setCreatedAt(LocalDateTime.now());
            vacation.setStatus(Vacation.VacationStatus.PENDING);
        }
        
        Vacation saved = vacationRepository.save(vacation);
        
        // Observer патерн
        EventManager.getInstance().notify(new HrmEvent(
            EventType.VACATION_REQUESTED,
            "Заявка на відпустку від " + saved.getEmployee().getFullName(),
            saved
        ));
        
        return saved;
    }
    
    public Vacation approve(String id) {
        Optional<Vacation> opt = vacationRepository.findById(id);
        if (opt.isPresent()) {
            Vacation vacation = opt.get();
            vacation.setStatus(Vacation.VacationStatus.APPROVED);
            vacation.setApprovedAt(LocalDateTime.now());
            
            // Оновлення статусу співробітника
            Employee employee = vacation.getEmployee();
            switch (vacation.getType()) {
                case VACATION, UNPAID_LEAVE -> employee.setStatus(Employee.EmployeeStatus.ON_VACATION);
                case SICK_LEAVE -> employee.setStatus(Employee.EmployeeStatus.ON_SICK_LEAVE);
                case BUSINESS_TRIP -> employee.setStatus(Employee.EmployeeStatus.ON_BUSINESS_TRIP);
            }
            employeeService.save(employee);
            
            Vacation saved = vacationRepository.save(vacation);
            
            EventManager.getInstance().notify(new HrmEvent(
                EventType.VACATION_APPROVED,
                "Відпустку затверджено для " + saved.getEmployee().getFullName(),
                saved
            ));
            
            return saved;
        }
        return null;
    }
    
    public Vacation reject(String id) {
        Optional<Vacation> opt = vacationRepository.findById(id);
        if (opt.isPresent()) {
            Vacation vacation = opt.get();
            vacation.setStatus(Vacation.VacationStatus.REJECTED);
            
            Vacation saved = vacationRepository.save(vacation);
            
            EventManager.getInstance().notify(new HrmEvent(
                EventType.VACATION_REJECTED,
                "Відпустку відхилено для " + saved.getEmployee().getFullName(),
                saved
            ));
            
            return saved;
        }
        return null;
    }
    
    public void deleteById(String id) {
        vacationRepository.deleteById(id);
    }
    
    // Статистика
    public long countByType(Vacation.VacationType type, LocalDate from, LocalDate to) {
        return vacationRepository.countByTypeAndStartDateBetween(type, from, to);
    }
    
    public long countVacations(LocalDate from, LocalDate to) {
        return countByType(Vacation.VacationType.VACATION, from, to);
    }
    
    public long countSickLeaves(LocalDate from, LocalDate to) {
        return countByType(Vacation.VacationType.SICK_LEAVE, from, to);
    }
    
    public long countBusinessTrips(LocalDate from, LocalDate to) {
        return countByType(Vacation.VacationType.BUSINESS_TRIP, from, to);
    }
}
