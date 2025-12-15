package com.hrm.service;

import com.hrm.model.Employee;
import com.hrm.model.Department;
import com.hrm.model.Vacation;
import com.hrm.model.Attendance;
import com.hrm.repository.EmployeeRepository;
import com.hrm.repository.VacationRepository;
import com.hrm.repository.AttendanceRepository;
import com.hrm.pattern.EventObserver.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Сервіс для роботи зі співробітниками
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private VacationRepository vacationRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> findById(String id) {
        return employeeRepository.findById(id);
    }

    public List<Employee> findByDepartment(Department department) {
        return employeeRepository.findByDepartment(department);
    }

    public List<Employee> findByDepartmentId(String departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }

    public List<Employee> findByStatus(Employee.EmployeeStatus status) {
        return employeeRepository.findByStatus(status);
    }

    public Employee save(Employee employee) {
        boolean isNew = employee.getId() == null;

        if (isNew) {
            employee.setCreatedAt(LocalDateTime.now());
            employee.setStatus(Employee.EmployeeStatus.ACTIVE);
        }
        employee.setUpdatedAt(LocalDateTime.now());

        Employee saved = employeeRepository.save(employee);

        // Використання Observer патерну
        if (isNew) {
            EventManager.getInstance().notify(new HrmEvent(
                    EventType.EMPLOYEE_HIRED,
                    "Новий співробітник: " + saved.getFullName(),
                    saved
            ));
        }

        return saved;
    }

    public void deleteById(String id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        employee.ifPresent(emp -> {
            // Каскадне видалення пов'язаних записів
            // Видаляємо всі відпустки співробітника
            List<Vacation> vacations =
                    vacationRepository.findByEmployeeId(id);
            vacationRepository.deleteAll(vacations);

            // Видаляємо всі записи відвідуваності
            List<Attendance> attendances =
                    attendanceRepository.findByEmployeeId(id);
            attendanceRepository.deleteAll(attendances);

            // Сповіщення про звільнення
            EventManager.getInstance().notify(new HrmEvent(
                    EventType.EMPLOYEE_DISMISSED,
                    "Співробітник звільнений: " + emp.getFullName(),
                    emp
            ));
        });
        employeeRepository.deleteById(id);
    }

    public long countByDepartmentId(String departmentId) {
        return employeeRepository.countByDepartmentId(departmentId);
    }

    public long count() {
        return employeeRepository.count();
    }

    public double getTotalSalary() {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getSalary() != null)
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    public List<Employee> search(String query) {
        return
                employeeRepository.findByLastNameContainingIgnoreCase(query);
    }
}
