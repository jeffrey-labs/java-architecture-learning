package com.easy.javaarchitecturelearning.java_version.demo.case1;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OrderProcessorFactory {

    private final Map<String, OrderProcessTemplate> processorMap = new HashMap<>();

    // 构造时注入所有子类 Bean
    public OrderProcessorFactory(List<OrderProcessTemplate> processors) {
        for (OrderProcessTemplate processor : processors) {
            // 通过反射获取 @OrderType 注解值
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