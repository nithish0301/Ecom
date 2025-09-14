package com.projectsq.ecommercem.Controller;

import com.projectsq.ecommercem.DTO.ReviewDTO;
import com.projectsq.ecommercem.DTO.UpdateQuantityRequest;
import com.projectsq.ecommercem.Model.Product;
import com.projectsq.ecommercem.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping
    public List<Product> allproducts(){
        return productService.getallproducts();
    }

    @GetMapping("/getprod/{id}")
    public Product getProductById(@PathVariable  Long id){
        return productService.findById(id);
    }


    @PostMapping("/register")
    public Product saveProduct(@Valid @RequestBody Product product){
        return productService.save(product);
    }

    @PostMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id,@RequestBody Product product){
        //Long id  = product.getProductId();
        return productService.updateproduct(id,product);
    }

    @PostMapping("/updateQuantity")
    public Product updateQuantity(@RequestBody UpdateQuantityRequest request){
        long id = request.getProductId();
        int quantity = request.getQuantity();
        return productService.updateQuantity(id,quantity);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Product> deleteProduct(@RequestParam  Long id){
        productService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/writereview")
    public Product writeReview(@RequestBody ReviewDTO reviewDTO){
        return productService.writeReview(reviewDTO);
    }






    // updating without dto


//    @PostMapping("/update/Quantity/{id}")
//    public Product updateQuantity(@PathVariable Long id , @RequestParam Integer quantity){
//        return productService.updateQuantity(id,quantity);
//    }



}

