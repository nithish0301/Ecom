package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    public Optional<Order> findById(Long id);
    public boolean existsById(Long id);
}
