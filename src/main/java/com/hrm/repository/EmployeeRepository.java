package com.hrm.repository;

import com.hrm.model.Employee;
import com.hrm.model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;
import java.util.List;

// Репозиторій для роботи зі співробітниками
@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    
    List<Employee> findByDepartment(Department department);
    
    List<Employee> findByDepartmentId(String departmentId);
    
    List<Employee> findByStatus(Employee.EmployeeStatus status);
    
    long countByDepartment(Department department);
    
    long countByDepartmentId(String departmentId);
    
    List<Employee> findByLastNameContainingIgnoreCase(String lastName);
    
    boolean existsByEmail(String email);
}
