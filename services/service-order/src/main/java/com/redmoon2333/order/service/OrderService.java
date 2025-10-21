package com.redmoon2333.order.service;


import com.redmoon2333.order.Order;

public interface OrderService {
    Order createOrder(Long userId, Long productId);
}
