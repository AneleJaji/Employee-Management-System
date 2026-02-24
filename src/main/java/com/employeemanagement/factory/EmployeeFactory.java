package com.employeemanagement.factory;

import com.employeemanagement.domain.Employee;
import com.employeemanagement.domain.Salary;

import java.math.BigDecimal;

public final class EmployeeFactory {
    private EmployeeFactory() {
    }

    public static Employee createFullTimeEmployee(String id, String name, String email, int age, BigDecimal baseSalary) {
        Salary salary = new Salary(baseSalary, BigDecimal.ZERO, new BigDecimal("0.20"));
        return Employee.builder()
                .id(id)
                .name(name)
                .email(email)
                .age(age)
                .salary(salary)
                .employmentType(Employee.EmploymentType.FULL_TIME)
                .build();
    }

    public static Employee createPartTimeEmployee(String id, String name, String email, int age, BigDecimal baseSalary) {
        Salary salary = new Salary(baseSalary, BigDecimal.ZERO, new BigDecimal("0.10"));
        return Employee.builder()
                .id(id)
                .name(name)
                .email(email)
                .age(age)
                .salary(salary)
                .employmentType(Employee.EmploymentType.PART_TIME)
                .build();
    }
}
