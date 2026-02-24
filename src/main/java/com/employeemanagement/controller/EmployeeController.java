package com.employeemanagement.controller;

import com.employeemanagement.controller.dto.BonusRequest;
import com.employeemanagement.controller.dto.EmployeeRequest;
import com.employeemanagement.domain.Address;
import com.employeemanagement.domain.Department;
import com.employeemanagement.domain.Employee;
import com.employeemanagement.domain.Role;
import com.employeemanagement.domain.Salary;
import com.employeemanagement.factory.EmployeeFactory;
import com.employeemanagement.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody EmployeeRequest request) {
        Employee baseEmployee = createFromFactory(request);
        Employee employee = baseEmployee.toBuilder()
                .address(toAddress(request))
                .department(new Department(
                        request.getDepartmentId() != null ? request.getDepartmentId() : "dept-default",
                        request.getDepartmentName() != null ? request.getDepartmentName() : "Default"))
                .role(new Role(
                        request.getRoleId() != null ? request.getRoleId() : "role-default",
                        request.getRoleTitle() != null ? request.getRoleTitle() : "Employee"))
                .salary(mergeSalary(baseEmployee.getSalary(), request))
                .build();
        return service.create(employee);
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable String id, @RequestBody EmployeeRequest request) {
        Employee baseEmployee = createFromFactory(request);
        Employee employee = baseEmployee.toBuilder()
                .id(id)
                .address(toAddress(request))
                .department(new Department(
                        request.getDepartmentId() != null ? request.getDepartmentId() : "dept-default",
                        request.getDepartmentName() != null ? request.getDepartmentName() : "Default"))
                .role(new Role(
                        request.getRoleId() != null ? request.getRoleId() : "role-default",
                        request.getRoleTitle() != null ? request.getRoleTitle() : "Employee"))
                .salary(mergeSalary(baseEmployee.getSalary(), request))
                .build();
        return service.update(id, employee);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @PostMapping("/{id}/bonus")
    public Employee applyBonus(@PathVariable String id, @RequestBody BonusRequest request) {
        return service.applyBonus(id, request.getAmount());
    }

    private Employee createFromFactory(EmployeeRequest request) {
        if (request.getEmploymentType() == Employee.EmploymentType.PART_TIME) {
            return EmployeeFactory.createPartTimeEmployee(
                    request.getId(),
                    request.getName(),
                    request.getEmail(),
                    request.getAge(),
                    request.getBaseSalary());
        }
        return EmployeeFactory.createFullTimeEmployee(
                request.getId(),
                request.getName(),
                request.getEmail(),
                request.getAge(),
                request.getBaseSalary());
    }

    private Address toAddress(EmployeeRequest request) {
        return new Address(
                request.getStreet() != null ? request.getStreet() : "N/A",
                request.getCity() != null ? request.getCity() : "N/A",
                request.getState() != null ? request.getState() : "N/A",
                request.getPostalCode() != null ? request.getPostalCode() : "N/A",
                request.getCountry() != null ? request.getCountry() : "N/A");
    }

    private Salary mergeSalary(Salary baseSalary, EmployeeRequest request) {
        BigDecimal taxRate = request.getTaxRate();
        if (taxRate == null) {
            return baseSalary;
        }
        return baseSalary.withTaxRate(taxRate);
    }
}
