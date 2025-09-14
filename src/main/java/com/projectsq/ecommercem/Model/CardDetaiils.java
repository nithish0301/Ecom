package com.projectsq.ecommercem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Data
public class CardDetaiils {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardid;


    @Transient
    @NotBlank(message = "card details cannot be empty")
    @Size(min = 16,max = 16,message = "please enter valid card number")
    private String cardNumber;


    @Column(nullable = false)
    private String expiryMonth;

    @Column(nullable = false)
    private String expiryYear;

    @Column(nullable = false)
    @NotBlank(message = "cvv is required")
    @Size(min=3,max = 4)
    private String cvv;




}
