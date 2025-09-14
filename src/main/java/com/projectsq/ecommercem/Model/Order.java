package com.projectsq.ecommercem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projectsq.ecommercem.Enum.Status;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private LocalDateTime orderDate;
    private Status status;

    @Column(nullable = false)
    private Status deliveryStatus;

    @ManyToOne
    @JoinColumn(name = "addressid")
    private Address ShippingAddress;

    //@Column(nullable = false)
    //private double unitprice;

    private Double tax;



    private Double totalprice;


    @ManyToOne
    @JoinColumn(name = "customerid")
    private Customer customer;


    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    // @NotBlank(message = "please add atleast one item")
    private List<OrderItems> orderItems;




}
