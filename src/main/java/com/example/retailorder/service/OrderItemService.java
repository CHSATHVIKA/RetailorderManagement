package com.example.retailorder.service;

import com.example.retailorder.entity.OrderItem;
import com.example.retailorder.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found with id: " + id));
    }

    public OrderItem createOrderItem(OrderItem item) {
        return orderItemRepository.save(item);
    }

    public OrderItem updateOrderItem(Long id, OrderItem details) {
        OrderItem item = getOrderItemById(id);
        item.setProduct(details.getProduct());
        item.setQuantity(details.getQuantity());
        item.setUnitPrice(details.getUnitPrice());
        item.setOrder(details.getOrder());
        return orderItemRepository.save(item);
    }

    public void deleteOrderItem(Long id) {
        OrderItem item = getOrderItemById(id);
        orderItemRepository.delete(item);
    }
}
