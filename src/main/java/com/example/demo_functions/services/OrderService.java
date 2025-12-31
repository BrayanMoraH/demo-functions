package com.example.demo_functions.services;

import com.example.demo_functions.models.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderService {


    public void processOrder(Order order){
        log.info("Processing order: {}", order.getOrderId());
        log.info("Customer: {}, Amount: ${}, Status: {}",
                order.getCustomerId(),
                order.getAmout(),
                order.getStatus());



        log.info("Order {} processed successfully!", order.getOrderId());
    }
}
