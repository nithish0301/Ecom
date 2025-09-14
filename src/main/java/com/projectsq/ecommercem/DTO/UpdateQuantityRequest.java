package com.projectsq.ecommercem.DTO;


import lombok.Data;

@Data
public class UpdateQuantityRequest {
    private Integer quantity;
    private Long productId;
}
