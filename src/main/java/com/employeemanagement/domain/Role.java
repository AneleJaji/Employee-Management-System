package com.employeemanagement.domain;

import java.util.Objects;

public final class Role {
    private final String id;
    private final String title;

    public Role(String id, String title) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = Objects.requireNonNull(title, "title");
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
