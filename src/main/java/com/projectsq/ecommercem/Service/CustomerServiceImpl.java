package com.projectsq.ecommercem.Service;

import com.projectsq.ecommercem.Model.Customer;
import com.projectsq.ecommercem.Repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public Customer createCustomer(Customer customer) {
        String email = customer.getEmail();
        if(customerRepository.findByEmail(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Customer with this Email already exists");
        }
        return customerRepository.save(customer);
    }


    // update customer

    @Override
    public Customer updateCustomer(String email, Customer customer) {
        Customer current =  (customerRepository.findByEmail(email)).orElseThrow
                (()-> new RuntimeException("Customer not found"));
        current.setName(customer.getName());
        current.setAddress(customer.getAddress());
        current.setPhone(customer.getPhone());
        return customerRepository.save(current);
        }


    @Override
    public Customer getCustomerById(Long id) {
        Customer currentCustomer =  customerRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.CONFLICT,"Customer not found"));
        return currentCustomer;
    }


    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public void deleteCustomerById(Long id) {
        customerRepository.deleteById(id);

   }
}
