package com.employeemanagement.util;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.regex.Pattern;

public final class ValidationUtil {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private ValidationUtil() {
    }

    public static void validateEmail(String email) {
        Objects.requireNonNull(email, "email");
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email");
        }
    }

    public static void validateIdNumber(String id) {
        Objects.requireNonNull(id, "id");
        if (id.isBlank() || id.length() < 3) {
            throw new IllegalArgumentException("Invalid id");
        }
    }

    public static void validateSalaryRange(BigDecimal salary, BigDecimal min, BigDecimal max) {
        Objects.requireNonNull(salary, "salary");
        Objects.requireNonNull(min, "min");
        Objects.requireNonNull(max, "max");
        if (salary.compareTo(min) < 0 || salary.compareTo(max) > 0) {
            throw new IllegalArgumentException("Salary out of range");
        }
    }

    public static void validateAge(int age) {
        if (age < 18 || age > 70) {
            throw new IllegalArgumentException("Invalid age");
        }
    }
}
