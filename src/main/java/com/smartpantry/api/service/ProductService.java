
package com.smartpantry.api.service;

import com.smartpantry.api.model.Product;
import com.smartpantry.api.repository.ProductRepository;
import com.smartpantry.api.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Inyeccion del repositorio
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Registrar producto
    public Product create(Product product) {
        return productRepository.save(product);
    }

    // Consultar todos los productos
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // Consultar producto por ID
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No se encontro el producto con ID: " + id
                        )
                );
    }

    // Actualizar producto
    public Product update(Long id, Product product) {

        Product existingProduct = findById(id);

        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setExpirationDate(product.getExpirationDate());
        existingProduct.setPrice(product.getPrice());

        return productRepository.save(existingProduct);
    }

    // Eliminar producto
    public boolean delete(Long id) {

        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "No se encontro el producto con ID: " + id
            );
        }

        productRepository.deleteById(id);

        return true;
    }
}

