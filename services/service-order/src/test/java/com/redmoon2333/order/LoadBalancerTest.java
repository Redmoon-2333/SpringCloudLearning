package com.redmoon2333.order;

import com.alibaba.nacos.shaded.io.grpc.LoadBalancer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class LoadBalancerTest {
    @Autowired
    LoadBalancerClient loadBalancerClient;

    @Test
    public void testLoadBalancer() {
        ServiceInstance serviceInstance = loadBalancerClient.choose("service-product");
        System.out.println(serviceInstance.getHost() + ":" + serviceInstance.getPort());
        serviceInstance = loadBalancerClient.choose("service-product");
        System.out.println(serviceInstance.getHost() + ":" + serviceInstance.getPort());
        serviceInstance = loadBalancerClient.choose("service-product");
        System.out.println(serviceInstance.getHost() + ":" + serviceInstance.getPort());
        serviceInstance = loadBalancerClient.choose("service-product");
        System.out.println(serviceInstance.getHost() + ":" + serviceInstance.getPort());
        serviceInstance = loadBalancerClient.choose("service-product");
        System.out.println(serviceInstance.getHost()+":"+serviceInstance.getPort());
    }
}
