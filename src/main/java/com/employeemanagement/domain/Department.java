package com.employeemanagement.domain;

import java.util.Objects;

public final class Department {
    private final String id;
    private final String name;

    public Department(String id, String name) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
