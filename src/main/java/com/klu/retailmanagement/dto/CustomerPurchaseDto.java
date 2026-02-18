package com.klu.retailmanagement.dto;

import java.math.BigDecimal;

public class CustomerPurchaseDto {

    private Long customerId;
    private String customerName;
    private BigDecimal totalSpent;

    public CustomerPurchaseDto() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long id) { this.customerId = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String name) { this.customerName = name; }

    public BigDecimal getTotalSpent() { return totalSpent; }
    public void setTotalSpent(BigDecimal amount) { this.totalSpent = amount; }
}
