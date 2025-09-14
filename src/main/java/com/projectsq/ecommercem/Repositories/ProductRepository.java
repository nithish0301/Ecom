package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    public Optional<Product> findByProductId(Long id);

    public Optional<Product> findByTitle(String name);

    public boolean existsByTitle(String title);
}
