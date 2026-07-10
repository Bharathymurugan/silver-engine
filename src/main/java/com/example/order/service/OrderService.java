package com.example.order.service;

import com.example.order.Repository.OrderRepository;
import com.example.order.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public String placeOrder(Order order){

        String url =
                "http://localhost:8081/inventory/check/"
                        + order.getProductName();

        Boolean available =
                restTemplate.getForObject(
                        url,
                        Boolean.class);

        if(available){

            repository.save(order);

            return "Order Placed Successfully";

        }

        return "Product Out Of Stock";

    }

}
