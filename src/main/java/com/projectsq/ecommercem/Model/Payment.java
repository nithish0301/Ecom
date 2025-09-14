package com.projectsq.ecommercem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projectsq.ecommercem.Enum.ModeP;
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
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentid;

    // enum - debit/credit
    @Enumerated(EnumType.STRING)
    private ModeP mode;



    //DTO card Details
    @OneToOne(cascade = CascadeType.ALL)
    private CardDetaiils cardDetails;


    private String confirmationcode;

    private double totalamount;



    private String paymentstatus;

    @OneToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;





}
