
package com.smartpantry.api.repository;

import com.smartpantry.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}
