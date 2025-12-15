package com.hrm.service;

import com.hrm.model.Department;
import com.hrm.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Сервіс для роботи з відділами
@Service
public class DepartmentService {
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }
    
    public Optional<Department> findById(String id) {
        return departmentRepository.findById(id);
    }
    
    public Department save(Department department) {
        if (department.getCreatedAt() == null) {
            department.setCreatedAt(LocalDateTime.now());
        }
        return departmentRepository.save(department);
    }
    
    public void deleteById(String id) {
        departmentRepository.deleteById(id);
    }
    
    public boolean existsByName(String name) {
        return departmentRepository.existsByName(name);
    }
}
