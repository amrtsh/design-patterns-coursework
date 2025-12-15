package com.hrm.repository;

import com.hrm.model.Vacation;
import com.hrm.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

// Репозиторій для роботи з відпустками
@Repository
public interface VacationRepository extends MongoRepository<Vacation, String> {
    
    List<Vacation> findByEmployee(Employee employee);
    
    List<Vacation> findByEmployeeId(String employeeId);
    
    List<Vacation> findByStatus(Vacation.VacationStatus status);
    
    List<Vacation> findByType(Vacation.VacationType type);
    
    List<Vacation> findByStartDateBetween(LocalDate start, LocalDate end);
    
    List<Vacation> findByTypeAndStartDateBetween(Vacation.VacationType type, LocalDate start, LocalDate end);
    
    long countByTypeAndStartDateBetween(Vacation.VacationType type, LocalDate start, LocalDate end);
}
