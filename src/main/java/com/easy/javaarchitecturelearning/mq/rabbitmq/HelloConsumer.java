package com.easy.javaarchitecturelearning.mq.rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.mq.rabbitmq.enabled", havingValue = "true")
public class HelloConsumer {

    /**
     * 监听队列
     * queues: 指定要监听的队列名称
     */
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void processMessage(String message) {
        System.out.println("RabbitMQ 消费者接收到消息 >>>>>>: " + message);
        // 在这里处理你的业务逻辑
    }
}
