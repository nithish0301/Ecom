package com.projectsq.ecommercem.Controller;

import com.projectsq.ecommercem.Model.Customer;
import com.projectsq.ecommercem.Model.Product;
import com.projectsq.ecommercem.Repositories.CustomerRepository;
import com.projectsq.ecommercem.Service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> allcustomers() {
        return customerService.getAllCustomers();
    }

    @PostMapping("/register")
    public Customer createCustomer(@Valid @RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @PostMapping("/update")
    public Customer updateCustomer(@Valid @RequestBody  Customer customer) {
        //customer doesnt know what id has been asigned
        String email = customer.getEmail();
        return customerService.updateCustomer(email, customer);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Product> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomerById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
