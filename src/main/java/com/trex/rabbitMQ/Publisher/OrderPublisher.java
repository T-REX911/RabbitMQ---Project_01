package com.trex.rabbitMQ.Publisher;

import com.trex.rabbitMQ.Config.MessagingConfig;
import com.trex.rabbitMQ.Dto.Order;
import com.trex.rabbitMQ.Dto.OrderStatus;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/order")
public class OrderPublisher {
    @Autowired
    private RabbitTemplate template;

    @PostMapping("/{restaurantName}")
    public String bookOrder(@RequestBody Order order,@PathVariable String restaurantName){
        order.setId(UUID.randomUUID().toString());

        OrderStatus orderStatus = new OrderStatus(order,"PROCESSING","Order placed successfully in " + restaurantName);
        template.convertAndSend(MessagingConfig.EXCHANGE,MessagingConfig.ROUTING_KEY,orderStatus);
        return "Success";
    }
}
