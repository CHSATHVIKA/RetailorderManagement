package com.klu.retailmanagement.dto;

import java.util.List;

public class OrderRequestDto {

    private Long customerId;
    private List<OrderItemRequestDto> items;
    private String shippingAddress;
    private String paymentMode;

    public OrderRequestDto() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long id) { this.customerId = id; }

    public List<OrderItemRequestDto> getItems() { return items; }
    public void setItems(List<OrderItemRequestDto> items) { this.items = items; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String address) { this.shippingAddress = address; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String mode) { this.paymentMode = mode; }
}
