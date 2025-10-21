package com.redmoon2333.product.service.impl;

import com.redmoon2333.product.service.ProductService;
import org.springframework.stereotype.Service;
import com.redmoon2333.product.Product;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public Product getProduct(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setName("name"+productId);
        product.setPrice(new BigDecimal("100.00"));
        product.setNum(100);
//
//        try {
//            TimeUnit.SECONDS.sleep(100);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        return product;
    }
}
