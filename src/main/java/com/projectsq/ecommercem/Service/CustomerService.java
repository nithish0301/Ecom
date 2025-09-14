package com.projectsq.ecommercem.Service;

import com.projectsq.ecommercem.Model.Customer;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Customer getCustomerById(Long id);
    List<Customer> getAllCustomers();

    void deleteCustomerById(Long id);

    Customer updateCustomer(String email, Customer customer);



}
