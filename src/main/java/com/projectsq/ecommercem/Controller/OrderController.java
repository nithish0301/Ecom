package com.projectsq.ecommercem.Controller;

import com.projectsq.ecommercem.DTO.OrderItemsDTO;
import com.projectsq.ecommercem.DTO.OrderRequestDTO;
import com.projectsq.ecommercem.Model.Order;
import com.projectsq.ecommercem.Service.OrderService;
import com.projectsq.ecommercem.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;


    @GetMapping
    public List<Order> getallorders(){
        return orderService.findAllOrders();
    }

    @PostMapping("/create")
    public Order SaveOrder(@Valid @RequestBody OrderRequestDTO itemsrequest){
        return orderService.saveOrder(itemsrequest);
    }

    @GetMapping("/cancel/{ordid}/{custid}")
    public Order cancel(@PathVariable Long ordid,@PathVariable Long custid) {
        return orderService.cancel(ordid,custid);
    }


    @PostMapping("/update/{id}")
    public Order update(@PathVariable Long id,@RequestBody Order order){
        return orderService.update(id,order);
    }

}
