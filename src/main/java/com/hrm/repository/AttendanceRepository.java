package com.hrm.repository;

import com.hrm.model.Attendance;
import com.hrm.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// Репозиторій для обліку робочого часу
@Repository
public interface AttendanceRepository extends MongoRepository<Attendance, String> {
    
    List<Attendance> findByEmployee(Employee employee);
    
    List<Attendance> findByEmployeeId(String employeeId);
    
    List<Attendance> findByDate(LocalDate date);
    
    List<Attendance> findByDateBetween(LocalDate start, LocalDate end);
    
    Optional<Attendance> findByEmployeeAndDate(Employee employee, LocalDate date);
    
    List<Attendance> findByEmployeeIdAndDateBetween(String employeeId, LocalDate start, LocalDate end);
}
