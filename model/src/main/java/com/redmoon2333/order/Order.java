package com.redmoon2333.order;

import com.redmoon2333.product.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private Long id;
    private Long userId;
    private BigDecimal totalPrice;
    private String nickName;
    private String address;
    private List<Product> productList;
}
