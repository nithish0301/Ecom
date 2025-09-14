package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Customer;
import com.projectsq.ecommercem.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    public Optional<Customer> findByEmail(String email);



}
