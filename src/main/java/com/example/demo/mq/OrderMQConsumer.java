package com.example.demo.mq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderMQConsumer {
    @RabbitListener(queues = RabbitMQConfig.ORDER_QUEUE)
    public void onMessage(String message) {
        System.out.println("收到消息: " + message);
    }
}
