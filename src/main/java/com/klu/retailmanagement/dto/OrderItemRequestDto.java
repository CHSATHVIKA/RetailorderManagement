package com.klu.retailmanagement.dto;


public class OrderItemRequestDto { 

   private Long productId; 
   private int quantity; 

   public OrderItemRequestDto() {} 

   public Long getProductId() { return productId; } 
   public void setProductId(Long id) { this.productId = id; } 
   public int getQuantity() { return quantity; } 
   public void setQuantity(int q) { this.quantity = q; } 
} 