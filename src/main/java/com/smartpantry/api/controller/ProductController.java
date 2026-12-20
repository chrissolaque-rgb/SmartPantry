
package com.smartpantry.api.controller;

import com.smartpantry.api.model.Product;
import com.smartpantry.api.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Registrar producto
    @PostMapping
    public ResponseEntity<Product> create(
            @Valid @RequestBody Product product) {

        Product saved = productService.create(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // Consultar todos los productos
    @GetMapping
    public List<Product> findAll() {
        return productService.findAll();
    }

    // Consultar producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(
            @PathVariable Long id) {

        Product product = productService.findById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    // Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {

        Product updated = productService.update(id, product);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        boolean deleted = productService.delete(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}

