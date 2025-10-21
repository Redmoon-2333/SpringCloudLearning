package com.redmoon2333.order.feign;

import com.redmoon2333.order.feign.fallback.ProductFeignClientFallback;
import com.redmoon2333.product.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-product",fallback = ProductFeignClientFallback.class)
public interface ProductFeignClient {

    // MVC的两套使用逻辑
    // 标注在Controller上是接受请求
    // 标注在FeignClient上是调用服务
    @GetMapping("/product/{id}")
    Product getProductById(@PathVariable("id") Long id);
}
