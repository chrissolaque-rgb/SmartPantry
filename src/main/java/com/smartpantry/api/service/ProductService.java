
package com.smartpantry.api.service;

import com.smartpantry.api.model.Product;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> products =
            new ConcurrentHashMap<>();

    private final AtomicLong counter = new AtomicLong(0);

    // Registrar producto
    public Product create(Product product) {

        Long id = counter.incrementAndGet();

        product.setId(id);

        products.put(id, product);

        return product;
    }

    // Consultar todos los productos
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    // Consultar producto por ID
    public Product findById(Long id) {
        return products.get(id);
    }

    // Actualizar producto
    public Product update(Long id, Product product) {

        if (!products.containsKey(id)) {
            return null;
        }

        product.setId(id);

        products.put(id, product);

        return product;
    }

    // Eliminar producto
    public boolean delete(Long id) {
        return products.remove(id) != null;
    }
}
