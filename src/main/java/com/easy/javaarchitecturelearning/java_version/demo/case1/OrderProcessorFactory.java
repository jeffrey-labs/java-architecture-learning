package com.easy.javaarchitecturelearning.java_version.demo.case1;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OrderProcessorFactory {

    private final Map<String, OrderProcessTemplate> processorMap = new HashMap<>();

    // Inject all subclass beans during construction
    public OrderProcessorFactory(List<OrderProcessTemplate> processors) {
        for (OrderProcessTemplate processor : processors) {
            // Retrieve the @OrderType annotation value via reflection
            OrderType annotation = processor.getClass().getAnnotation(OrderType.class);
            if (annotation != null) {
                processorMap.put(annotation.value(), processor);
            }
        }
    }

    public OrderProcessTemplate getProcessor(String orderType) {
        OrderProcessTemplate processor = processorMap.get(orderType);
        if (processor == null) {
            throw new IllegalArgumentException("不支持的订单类型: " + orderType);
        }
        return processor;
    }
}