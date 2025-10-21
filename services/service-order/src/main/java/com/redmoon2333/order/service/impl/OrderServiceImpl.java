package com.redmoon2333.order.service.impl;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import com.redmoon2333.order.Order;
import com.redmoon2333.order.feign.ProductFeignClient;
import com.redmoon2333.order.service.OrderService;
import com.redmoon2333.product.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    RestTemplate restTemplate;

    @Autowired
    ProductFeignClient productFeignClient;
    @Override
    public Order createOrder(Long userId, Long productId) {
        System.out.println("开始创建订单");
        Product product = productFeignClient.getProductById(productId);
        Order order=new Order();
        order.setId(1L);
        order.setUserId(userId);
        order.setTotalPrice(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setNickName("小王");
        order.setAddress("上海");
        order.setProductList(List.of(product));

        return order;
    }

    private Product getProductFromRemote(Long productId) {
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");

        String url="http://service-product/product/"+productId;
        log.info("远程请求:{}",url);
        Product product=restTemplate.getForObject(url,Product.class);


        return product;
    }
}
