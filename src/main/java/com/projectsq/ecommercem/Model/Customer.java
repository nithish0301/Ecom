package com.projectsq.ecommercem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerid;


    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    private String name;


    @Column(nullable = false)
    @Email(message = "Invalid email")
    private String email;

//    @Column(nullable = false)
//    @NotBlank(message = "address cannot be empty")
//    private String address;


    @Column(nullable = false)
    @Pattern(regexp = "(^$|[0-9]{10})", message="Phone must be 10 digits")
    private String phone;

    //bidirectional mapping
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Order> orders ;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Review> reviews;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Address> address;




}
