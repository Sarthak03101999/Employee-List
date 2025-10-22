package com.example.ems.service;

import com.example.ems.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Employee create(Employee employee);
    Optional<Employee> findById(Long id);
    List<Employee> findAll();
    Employee update(Long id, Employee employee);
    void delete(Long id);
}
