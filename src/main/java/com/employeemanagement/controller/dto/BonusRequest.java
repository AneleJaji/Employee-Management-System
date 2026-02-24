package com.employeemanagement.controller.dto;

import java.math.BigDecimal;

public class BonusRequest {
    public BonusRequest() {
    }
    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
