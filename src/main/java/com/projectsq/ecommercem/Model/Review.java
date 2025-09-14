package com.projectsq.ecommercem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewid;

    private String comment;

    @ManyToOne
    @JoinColumn(name="customerid")
    private Customer customer;


    @ManyToOne
    @JoinColumn(name = "productid")
    @JsonIgnore
    private Product product;
}
