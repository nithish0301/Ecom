package com.projectsq.ecommercem.Repositories;

import com.projectsq.ecommercem.Model.Order;
import com.projectsq.ecommercem.Model.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItems,Integer> {
}
