package com.redmoon2333.product;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import com.alibaba.cloud.nacos.discovery.NacosServiceDiscovery;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
public class DiscoveryTest {
    @Autowired
    DiscoveryClient discoveryClient;

    @Autowired
    NacosServiceDiscovery nacosServiceDiscovery;

    @Test
    public void testNacosDiscoveryTest() throws Exception {
        for(String service : nacosServiceDiscovery.getServices()) {
            System.out.println(service);

            List<ServiceInstance> instances = nacosServiceDiscovery.getInstances(service);
            for(ServiceInstance instance : instances) {
                System.out.println("ip: "+instance.getHost());
                System.out.println("port: "+instance.getPort());
            }
        }
    }
    @Test
    public void testDiscoveryTest() {
        for(String service : discoveryClient.getServices()) {
            System.out.println(service);

            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for(ServiceInstance instance : instances) {
                System.out.println("ip: "+instance.getHost());
                System.out.println("port: "+instance.getPort());
            }
        }
    }
}
