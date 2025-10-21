package com.redmoon2333.order.feign.fallback;

import com.redmoon2333.order.feign.ProductFeignClient;
import com.redmoon2333.product.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@ Component
public class ProductFeignClientFallback implements ProductFeignClient {
    @Override
    public Product getProductById(Long id) {
        System.out.println("兜底返回");
        Product product=new Product();
        product.setId(id);
        product.setName("未知商品");
        product.setPrice(new BigDecimal("0.00"));
        product.setNum(0);
        return product;
    }
}
