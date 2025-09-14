package com.projectsq.ecommercem.Service;


import com.projectsq.ecommercem.DTO.OrderRequestDTO;
import com.projectsq.ecommercem.DTO.ReviewDTO;
import com.projectsq.ecommercem.Model.Product;

import java.util.List;

public interface ProductService {
    public Product findById(Long id);

    public List<Product> getallproducts();

    public Product save(Product product);

    public Product updateQuantity(Long id, Integer quantity);
    public void deleteById(Long id);

    public Product updateproduct(Long id ,Product product);

    public Product writeReview(ReviewDTO reviewDTO);

}
