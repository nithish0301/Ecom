package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Customer;
import com.projectsq.ecommercem.Model.Product;
import com.projectsq.ecommercem.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
    public Optional<Review> findByCustomerAndProduct(Customer customer, Product product);

}
