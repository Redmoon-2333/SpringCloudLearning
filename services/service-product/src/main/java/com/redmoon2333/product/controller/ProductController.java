package com.redmoon2333.product.controller;


import com.redmoon2333.product.Product;
import com.redmoon2333.product.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    
    @Autowired
    ProductService productService;

    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable("id") Long productId,
                              HttpServletRequest request) {
        String header=request.getHeader("X-Token");
        System.out.println("X-Token:"+header);;
        Product product = productService.getProduct(productId);
        return product;
    }
}
