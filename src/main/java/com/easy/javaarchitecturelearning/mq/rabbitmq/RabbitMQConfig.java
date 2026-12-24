package com.easy.javaarchitecturelearning.mq.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.mq.rabbitmq.enabled", havingValue = "true")
public class RabbitMQConfig {

    // 定义队列名称、交换机名称、路由Key
    public static final String QUEUE_NAME = "hello.queue";
    public static final String EXCHANGE_NAME = "hello.exchange";
    public static final String ROUTING_KEY = "hello.key";

    /**
     * 创建队列
     * durable: 持久化，重启后队列不丢失
     */
    @Bean
    public Queue helloQueue() {
        return QueueBuilder.durable(QUEUE_NAME).build();
    }

    /**
     * 创建交换机 (这里以 DirectExchange 为例)
     */
    @Bean
    public DirectExchange helloExchange() {
        return ExchangeBuilder.directExchange(EXCHANGE_NAME).durable(true).build();
    }

    /**
     * 绑定队列到交换机
     */
    @Bean
    public Binding helloBinding() {
        return BindingBuilder.bind(helloQueue())
                .to(helloExchange())
                .with(ROUTING_KEY);
    }
}
