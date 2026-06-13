package com.textile.service;

import com.textile.model.*;
import com.textile.repository.OrderRepository;
import com.textile.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    
    private OrderService orderService;
    
    @Mock
    private OrderRepository orderRepository;
    
    @Mock
    private ProductRepository productRepository;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orderService = new OrderService(orderRepository, productRepository);
    }
    
    @Test
    void testCreateOrder_Success() {
        // Arrange
        Product product = Product.builder()
                .id(1L)
                .name("Cotton Fabric")
                .stock(100)
                .build();
        
        OrderItem item = OrderItem.builder()
                .productId(1L)
                .productName("Cotton Fabric")
                .quantity(5)
                .price(BigDecimal.valueOf(100.00))
                .build();
        
        Order order = Order.builder()
                .customerName("John Doe")
                .customerEmail("john@example.com")
                .deliveryAddress("123 Main St")
                .items(new ArrayList<>(List.of(item)))
                .build();
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        
        // Act
        Order created = orderService.createOrder(order);
        
        // Assert
        assertNotNull(created);
        assertEquals("John Doe", created.getCustomerName());
        verify(orderRepository, times(1)).save(any(Order.class));
    }
    
    @Test
    void testCreateOrder_InsufficientStock() {
        // Arrange
        Product product = Product.builder()
                .id(1L)
                .stock(2)
                .build();
        
        OrderItem item = OrderItem.builder()
                .productId(1L)
                .quantity(10)
                .build();
        
        Order order = Order.builder()
                .items(new ArrayList<>(List.of(item)))
                .build();
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> orderService.createOrder(order));
    }
    
    @Test
    void testConfirmOrder_Success() {
        // Arrange
        Order order = Order.builder()
                .id(1L)
                .status(OrderStatus.PENDING)
                .build();
        
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        
        // Act
        orderService.confirmOrder(1L);
        
        // Assert
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        verify(orderRepository, times(1)).save(order);
    }
}