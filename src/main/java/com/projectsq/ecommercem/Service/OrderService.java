package com.projectsq.ecommercem.Service;


import com.projectsq.ecommercem.DTO.OrderRequestDTO;
import com.projectsq.ecommercem.Enum.Status;
import com.projectsq.ecommercem.Model.Order;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface OrderService {

    public Order saveOrder(OrderRequestDTO order);

    public Optional<Order> findOrderbyId(Long id);

    public List<Order> findAllOrders();

    public Order changeStatus(Long id, Status status);

    public Order cancel(Long orderid,Long customerid);

    public Order update(Long orderid,Order order);


}
