package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Address;
import com.projectsq.ecommercem.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
