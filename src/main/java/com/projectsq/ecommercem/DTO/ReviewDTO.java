package com.projectsq.ecommercem.DTO;

import lombok.Data;

@Data
public class ReviewDTO {
    private Long customerid;

    private Long productid;

    private String comment;
}
