package com.employeemanagement.domain;

import java.util.Objects;

public final class Employee {
    public enum EmploymentType {
        FULL_TIME,
        PART_TIME
    }

    private final String id;
    private final String name;
    private final String email;
    private final int age;
    private final Address address;
    private final Department department;
    private final Role role;
    private final Salary salary;
    private final EmploymentType employmentType;

    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.address = builder.address;
        this.department = builder.department;
        this.role = builder.role;
        this.salary = builder.salary;
        this.employmentType = builder.employmentType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Builder toBuilder() {
        return new Builder()
                .id(id)
                .name(name)
                .email(email)
                .age(age)
                .address(address)
                .department(department)
                .role(role)
                .salary(salary)
                .employmentType(employmentType);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public Address getAddress() {
        return address;
    }

    public Department getDepartment() {
        return department;
    }

    public Role getRole() {
        return role;
    }

    public Salary getSalary() {
        return salary;
    }

    public EmploymentType getEmploymentType() {
        return employmentType;
    }

    public static final class Builder {
        private String id;
        private String name;
        private String email;
        private int age;
        private Address address;
        private Department department;
        private Role role;
        private Salary salary;
        private EmploymentType employmentType;

        private Builder() {
        }

        public Builder id(String id) {
            this.id = Objects.requireNonNull(id, "id");
            return this;
        }

        public Builder name(String name) {
            this.name = Objects.requireNonNull(name, "name");
            return this;
        }

        public Builder email(String email) {
            this.email = Objects.requireNonNull(email, "email");
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder address(Address address) {
            this.address = address;
            return this;
        }

        public Builder department(Department department) {
            this.department = department;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder salary(Salary salary) {
            this.salary = Objects.requireNonNull(salary, "salary");
            return this;
        }

        public Builder employmentType(EmploymentType employmentType) {
            this.employmentType = Objects.requireNonNull(employmentType, "employmentType");
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }
}
