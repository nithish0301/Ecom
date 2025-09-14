package com.projectsq.ecommercem.DTO;

import com.projectsq.ecommercem.Model.Address;
import com.projectsq.ecommercem.Model.Payment;
import lombok.Data;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@Data
public class OrderRequestDTO {

     private Address shippingAddress;

     private Long customerId;

     private PaymentDto paymentdto;

     public List<OrderItemsDTO> orderitemdto;
}
