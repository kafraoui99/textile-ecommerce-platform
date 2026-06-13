package com.textile.service;

import com.textile.model.*;
import com.textile.repository.OrderRepository;
import com.textile.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    
    public Order createOrder(Order order) {
        order.setOrderNumber(generateOrderNumber());
        
        // Validate products and reserve stock
        for (OrderItem item : order.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found"));
            
            if (!product.isAvailable(item.getQuantity())) {
                throw new IllegalArgumentException("Insufficient stock for " + product.getName());
            }
            
            product.decreaseStock(item.getQuantity());
            productRepository.save(product);
        }
        
        return orderRepository.save(order);
    }
    
    public Optional<Order> getOrder(Long id) {
        return orderRepository.findById(id);
    }
    
    public Optional<Order> getOrderByNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    public List<Order> getCustomerOrders(String email) {
        return orderRepository.findByCustomerEmail(email);
    }
    
    public Order confirmOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.confirm();
        return orderRepository.save(order);
    }
    
    public Order shipOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.ship();
        return orderRepository.save(order);
    }
    
    public Order deliverOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.deliver();
        return orderRepository.save(order);
    }
    
    private String generateOrderNumber() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}