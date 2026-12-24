package com.easy.javaarchitecturelearning.mq.rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.mq.rabbitmq.enabled", havingValue = "true")
public class HelloConsumer {

    /**
     * Listen to the queue
     * queues: specifies the name of the queue to listen to
     */
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void processMessage(String message) {
        System.out.println("RabbitMQ 消费者接收到消息 >>>>>>: " + message);
        // Handle your business logic here
    }
}
