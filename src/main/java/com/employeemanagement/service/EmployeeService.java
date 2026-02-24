package com.employeemanagement.service;

import com.employeemanagement.domain.Department;
import com.employeemanagement.domain.Employee;
import com.employeemanagement.domain.Role;
import com.employeemanagement.domain.Salary;
import com.employeemanagement.repository.IEmployeeRepository;
import com.employeemanagement.util.ValidationUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {
    private static final BigDecimal MIN_SALARY = new BigDecimal("300.00");
    private static final BigDecimal MAX_SALARY = new BigDecimal("500000.00");

    private final IEmployeeRepository repository;

    public EmployeeService(IEmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(Employee employee) {
        validateEmployee(employee);
        if (repository.existsById(employee.getId())) {
            throw new IllegalArgumentException("Employee already exists");
        }
        return repository.save(employee);
    }

    public Employee getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee update(String id, Employee updated) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Employee not found");
        }
        validateEmployee(updated);
        return repository.save(updated);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Employee not found");
        }
        repository.deleteById(id);
    }

    public Employee applyBonus(String id, BigDecimal bonus) {
        Employee employee = getById(id);
        Salary updatedSalary = employee.getSalary().withBonus(bonus);
        Employee updated = employee.toBuilder().salary(updatedSalary).build();
        return repository.save(updated);
    }

    public Employee promoteEmployee(String id, Role newRole, Department newDepartment) {
        Employee employee = getById(id);
        Employee updated = employee.toBuilder()
                .role(newRole)
                .department(newDepartment)
                .build();
        return repository.save(updated);
    }

    public BigDecimal calculateNetSalary(String id) {
        Employee employee = getById(id);
        return employee.getSalary().calculateNet();
    }

    private void validateEmployee(Employee employee) {
        ValidationUtil.validateIdNumber(employee.getId());
        ValidationUtil.validateEmail(employee.getEmail());
        ValidationUtil.validateAge(employee.getAge());
        ValidationUtil.validateSalaryRange(employee.getSalary().getBaseAmount(), MIN_SALARY, MAX_SALARY);
    }
}
