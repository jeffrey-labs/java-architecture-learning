package com.easy.javaarchitecturelearning.mq.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.mq.rabbitmq.enabled", havingValue = "true")
public class RabbitMQConfig {

    // Define queue name, exchange name, and routing key
    public static final String QUEUE_NAME = "hello.queue";
    public static final String EXCHANGE_NAME = "hello.exchange";
    public static final String ROUTING_KEY = "hello.key";

    /**
     * Create the queue
     * durable: persistent so the queue is not lost after a restart
     */
    @Bean
    public Queue helloQueue() {
        return QueueBuilder.durable(QUEUE_NAME).build();
    }

    /**
     * Create the exchange (using DirectExchange as an example)
     */
    @Bean
    public DirectExchange helloExchange() {
        return ExchangeBuilder.directExchange(EXCHANGE_NAME).durable(true).build();
    }

    /**
     * Bind the queue to the exchange
     */
    @Bean
    public Binding helloBinding() {
        return BindingBuilder.bind(helloQueue())
                .to(helloExchange())
                .with(ROUTING_KEY);
    }
}
