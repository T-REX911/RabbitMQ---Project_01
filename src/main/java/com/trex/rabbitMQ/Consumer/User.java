package com.trex.rabbitMQ.Consumer;

import com.trex.rabbitMQ.Config.MessagingConfig;
import com.trex.rabbitMQ.Dto.OrderStatus;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class User {
    @RabbitListener(queues = MessagingConfig.QUEUE)
    public void consumeMessageFromQueue(OrderStatus status){
        System.out.println("Message received from queue: " + status);
    }
}
