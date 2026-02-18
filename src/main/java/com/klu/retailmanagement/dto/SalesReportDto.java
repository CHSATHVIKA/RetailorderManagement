package com.klu.retailmanagement.dto;


import java.math.BigDecimal;

public class SalesReportDto {

    private String productName;
    private int totalQuantitySold;
    private BigDecimal totalRevenue;

    public SalesReportDto() {}

    public String getProductName() { return productName; }
    public void setProductName(String name) { this.productName = name; }

    public int getTotalQuantitySold() { return totalQuantitySold; }
    public void setTotalQuantitySold(int qty) { this.totalQuantitySold = qty; }

    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(BigDecimal rev) { this.totalRevenue = rev; }
}
