package com.klu.retailmanagement.dto;

import java.math.BigDecimal;

public class TopProductDto {

    private String productName;
    private int soldQuantity;
    private BigDecimal revenue;

    public TopProductDto() {}

    public String getProductName() { return productName; }
    public void setProductName(String name) { this.productName = name; }

    public int getSoldQuantity() { return soldQuantity; }
    public void setSoldQuantity(int qty) { this.soldQuantity = qty; }

    public BigDecimal getRevenue() { return revenue; }
    public void setRevenue(BigDecimal rev) { this.revenue = rev; }
}
