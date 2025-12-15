package com.hrm.service;

import com.hrm.model.Attendance;
import com.hrm.model.Employee;
import com.hrm.repository.AttendanceRepository;
import com.hrm.pattern.EventObserver.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

// Сервіс для обліку робочого часу
@Service
public class AttendanceService {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    public List<Attendance> findAll() {
        return attendanceRepository.findAll();
    }
    
    public Optional<Attendance> findById(String id) {
        return attendanceRepository.findById(id);
    }
    
    public List<Attendance> findByEmployeeId(String employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }
    
    public List<Attendance> findByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }
    
    public List<Attendance> findByDateRange(LocalDate from, LocalDate to) {
        return attendanceRepository.findByDateBetween(from, to);
    }
    
    public Attendance checkIn(Employee employee) {
        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = attendanceRepository.findByEmployeeAndDate(employee, today);
        
        Attendance attendance;
        if (existing.isPresent()) {
            attendance = existing.get();
        } else {
            attendance = new Attendance();
            attendance.setEmployee(employee);
            attendance.setDate(today);
        }
        
        attendance.setCheckIn(LocalTime.now());
        attendance.setStatus(Attendance.AttendanceStatus.PRESENT);
        
        // Перевірка на запізнення (після 9:00)
        if (LocalTime.now().isAfter(LocalTime.of(9, 0))) {
            attendance.setStatus(Attendance.AttendanceStatus.LATE);
        }
        
        Attendance saved = attendanceRepository.save(attendance);
        
        EventManager.getInstance().notify(new HrmEvent(
            EventType.ATTENDANCE_MARKED,
            "Check-in: " + employee.getFullName(),
            saved
        ));
        
        return saved;
    }
    
    public Attendance checkOut(Employee employee) {
        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = attendanceRepository.findByEmployeeAndDate(employee, today);
        
        if (existing.isPresent()) {
            Attendance attendance = existing.get();
            attendance.setCheckOut(LocalTime.now());
            return attendanceRepository.save(attendance);
        }
        
        return null;
    }
    
    public Attendance save(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
    
    public void deleteById(String id) {
        attendanceRepository.deleteById(id);
    }
    
    // Статистика
    public double getTotalWorkedHours(String employeeId, LocalDate from, LocalDate to) {
        List<Attendance> records = attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, from, to);
        return records.stream()
                .mapToDouble(Attendance::getWorkedHours)
                .sum();
    }
}
