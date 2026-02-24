package com.employeemanagement.repository;

import com.employeemanagement.domain.Employee;

import java.util.List;
import java.util.Optional;

public interface IEmployeeRepository {
    Employee save(Employee employee);

    Optional<Employee> findById(String id);

    List<Employee> findAll();

    void deleteById(String id);

    boolean existsById(String id);
}
