package com.projectsq.ecommercem.DTO;

import com.projectsq.ecommercem.Model.Product;
import lombok.Data;

@Data
public class OrderItemsDTO {

    private Long productId;
    private Integer quantity;
}
