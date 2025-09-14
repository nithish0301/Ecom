package com.projectsq.ecommercem.Service;

import com.projectsq.ecommercem.DTO.ReviewDTO;
import com.projectsq.ecommercem.Exceptions.CustomerNotFoundException;
import com.projectsq.ecommercem.Exceptions.ProductAlreadyExistsException;
import com.projectsq.ecommercem.Exceptions.ProductNotFoundException;
import com.projectsq.ecommercem.Model.Customer;
import com.projectsq.ecommercem.Model.Product;
import com.projectsq.ecommercem.Model.Review;
import com.projectsq.ecommercem.Repositories.CustomerRepository;
import com.projectsq.ecommercem.Repositories.ProductRepository;
import com.projectsq.ecommercem.Repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ReviewRepository reviewRepository;


    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(
                () -> new ProductNotFoundException(id));
    }

    @Override
    public List<Product> getallproducts() {
        return productRepository.findAll();
    }

    @Override
    public Product save(Product product) {
        if(productRepository.existsByTitle(product.getTitle())){
            throw new ProductAlreadyExistsException(product.getTitle());
        }
        return productRepository.save(product);
    }


    //get unwraps optional to product
    @Override
    public Product updateQuantity(Long id, Integer quantity) {
        Optional<Product> current  = productRepository.findByProductId(id);
        if(current.isPresent()){
            current.get().setQuantity(quantity);
            return productRepository.save(current.get());
        }
        else{
            throw new ProductNotFoundException(id);
        }
    }

    public Product updateproduct(Long id,Product product){
        Optional<Product> current = productRepository.findByProductId(id);
        if(current.isPresent()) {
            current.get().setTitle(product.getTitle());
            current.get().setPrice(product.getPrice());
            current.get().setQuantity(product.getQuantity());
            current.get().setDescription(product.getDescription());

            return productRepository.save(current.get());
        }
        else{
            throw new ProductNotFoundException(id);
        }
    }


    @Override
    public void deleteById(Long id) {
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);
        }
        else{
            throw new ProductNotFoundException(id);
        }
    }

    public Product writeReview(ReviewDTO reviewreq) {

        Customer customer = customerRepository.findById(reviewreq.getCustomerid()).
                orElseThrow( ()-> new CustomerNotFoundException(reviewreq.getCustomerid()));
        Product product = productRepository.findById(reviewreq.getProductid()).
                orElseThrow(()-> new ProductNotFoundException(reviewreq.getProductid()));
        Optional<Review> rev = reviewRepository.findByCustomerAndProduct(customer, product);
        if(rev.isPresent()){
            rev.get().setComment(reviewreq.getComment());
        }
        else {
            Review review = new Review();
            review.setCustomer(customer);
            review.setProduct(product);
            review.setComment(reviewreq.getComment());
            reviewRepository.save(review);
        }
        //customerRepository.save(customer);
        //productRepository.save(product);
        return product;
    }


}
