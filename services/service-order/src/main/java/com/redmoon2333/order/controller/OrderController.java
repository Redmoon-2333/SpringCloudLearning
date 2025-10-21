package com.redmoon2333.order.controller;


import com.redmoon2333.order.Order;
import com.redmoon2333.order.properties.OrderProperties;
import com.redmoon2333.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

@RefreshScope
@RestController
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    OrderProperties orderProperties;
    @GetMapping("/config")
    public String config(){
        return "OderTimeout:"+orderProperties.getTimeout()
                +",OrderAutoConfirm:"+ orderProperties.getAutoConfirm()+
                ",dbUrl:"+orderProperties.getDbUrl();
    }
    @GetMapping("/create")
    public Order createOrder(@RequestParam("userId") Long userId
            , @RequestParam("productId") Long productId
    ) {
        Order order=orderService.createOrder(userId, productId);
        return order;
    }
}
