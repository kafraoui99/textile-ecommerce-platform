package com.textile.service;

import com.textile.model.Product;
import com.textile.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {
    
    private ProductService productService;
    
    @Mock
    private ProductRepository productRepository;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        productService = new ProductService(productRepository);
    }
    
    @Test
    void testCreateProduct_Success() {
        // Arrange
        Product product = Product.builder()
                .name("Textile Product")
                .price(BigDecimal.valueOf(100.00))
                .stock(10)
                .category("Cotton")
                .build();
        
        when(productRepository.save(product)).thenReturn(product);
        
        // Act
        Product created = productService.createProduct(product);
        
        // Assert
        assertNotNull(created);
        assertEquals("Textile Product", created.getName());
        verify(productRepository, times(1)).save(product);
    }
    
    @Test
    void testCreateProduct_NegativePrice_ThrowsException() {
        // Arrange
        Product product = Product.builder()
                .name("Invalid Product")
                .price(BigDecimal.valueOf(-50.00))
                .stock(10)
                .build();
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> productService.createProduct(product));
    }
    
    @Test
    void testCreateProduct_NegativeStock_ThrowsException() {
        // Arrange
        Product product = Product.builder()
                .name("Invalid Product")
                .price(BigDecimal.valueOf(100.00))
                .stock(-5)
                .build();
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> productService.createProduct(product));
    }
    
    @Test
    void testGetProduct_Found() {
        // Arrange
        Product product = Product.builder().id(1L).name("Product").build();
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        // Act
        Optional<Product> result = productService.getProduct(1L);
        
        // Assert
        assertTrue(result.isPresent());
        assertEquals("Product", result.get().getName());
    }
    
    @Test
    void testGetProduct_NotFound() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());
        
        // Act
        Optional<Product> result = productService.getProduct(999L);
        
        // Assert
        assertFalse(result.isPresent());
    }
}