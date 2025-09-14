package com.projectsq.ecommercem.DTO;

import com.projectsq.ecommercem.Enum.ModeP;
import com.projectsq.ecommercem.Model.CardDetaiils;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
public class PaymentDto {

    private ModeP mode;

    private CardDetaiils cardDetails;
}
