
package com.smartpantry.api.service;

import com.smartpantry.api.exception.ResourceNotFoundException;

import com.smartpantry.api.model.Product;
import com.smartpantry.api.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTests {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(
                1L,
                "Leche",
                "Lacteos",
                2,
                LocalDate.of(2027, 1, 15),
                new BigDecimal("4500")
        );
    }

    @Test
    void shouldCreateProduct() {

        when(productRepository.save(product)).thenReturn(product);

        Product result = productService.create(product);

        assertNotNull(result);
        assertEquals("Leche", result.getName());

        verify(productRepository).save(product);
    }

    @Test
    void shouldFindAllProducts() {

        when(productRepository.findAll()).thenReturn(List.of(product));

        List<Product> result = productService.findAll();

        assertEquals(1, result.size());
        assertEquals("Leche", result.get(0).getName());
    }

    @Test
    void shouldFindProductById() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = productService.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void shouldUpdateProduct() {

        Product updatedProduct = new Product(
                1L,
                "Leche entera",
                "Lacteos",
                5,
                LocalDate.of(2027, 2, 15),
                new BigDecimal("5000")
        );

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Product result = productService.update(1L, updatedProduct);

        assertEquals("Leche entera", result.getName());
        assertEquals(5, result.getQuantity());
        assertEquals(new BigDecimal("5000"), result.getPrice());
    }

    @Test
    void shouldDeleteProduct() {

        when(productRepository.existsById(1L)).thenReturn(true);

        boolean result = productService.delete(1L);

        assertTrue(result);
        verify(productRepository).deleteById(1L);
    }

@Test
void shouldThrowExceptionWhenDeletingNonexistentProduct() {

    when(productRepository.existsById(99L))
            .thenReturn(false);

    ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> productService.delete(99L)
    );

    assertEquals(
            "No se encontro el producto con ID: 99",
            exception.getMessage()
    );

    verify(productRepository, never()).deleteById(99L);
}

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.findById(99L)
        );

        assertEquals(
                "No se encontro el producto con ID: 99",
                exception.getMessage()
        );
    }

}