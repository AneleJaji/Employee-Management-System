package com.employeemanagement.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Salary {
    private final BigDecimal baseAmount;
    private final BigDecimal bonusAmount;
    private final BigDecimal taxRate;

    public Salary(BigDecimal baseAmount, BigDecimal bonusAmount, BigDecimal taxRate) {
        this.baseAmount = Objects.requireNonNull(baseAmount, "baseAmount");
        this.bonusAmount = Objects.requireNonNull(bonusAmount, "bonusAmount");
        this.taxRate = Objects.requireNonNull(taxRate, "taxRate");
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public BigDecimal getBonusAmount() {
        return bonusAmount;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public Salary withBonus(BigDecimal bonus) {
        BigDecimal updated = bonusAmount.add(bonus);
        return new Salary(baseAmount, updated, taxRate);
    }

    public Salary withTaxRate(BigDecimal updatedTaxRate) {
        return new Salary(baseAmount, bonusAmount, updatedTaxRate);
    }

    public BigDecimal calculateGross() {
        return baseAmount.add(bonusAmount);
    }

    public BigDecimal calculateTax() {
        return calculateGross().multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateNet() {
        return calculateGross().subtract(calculateTax());
    }
}
