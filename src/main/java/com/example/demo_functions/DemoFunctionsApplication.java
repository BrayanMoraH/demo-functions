package com.example.demo_functions;

import com.example.demo_functions.models.Order;
import com.example.demo_functions.services.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Consumer;

@SpringBootApplication
@Slf4j
public class DemoFunctionsApplication {

	public static void main(String[] args) {
		// empty unless using Custom runtime at which point it should include
		// SpringApplication.run(FunctionConfiguration.class, args);
	}


	@Bean
	public Consumer<Order> processOrder(OrderService orderService){
		return order -> {
			log.info("Received order from SQS: {}", order);
			try {
				orderService.processOrder(order);
			}catch (Exception e){
				log.error("Failed to process order: {}", order.getOrderId());
				throw new RuntimeException("Order processing failure", e);
			}
		};
	}

}
