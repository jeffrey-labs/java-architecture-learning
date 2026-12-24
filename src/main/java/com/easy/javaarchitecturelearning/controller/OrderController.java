package com.easy.javaarchitecturelearning.controller;

import com.acme.exception.BizException;
import com.easy.javaarchitecturelearning.error.OrderErrorCode;
import com.easy.javaarchitecturelearning.java_version.demo.case1.Order;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessTemplate;
import com.easy.javaarchitecturelearning.java_version.demo.case1.OrderProcessorFactory;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    private final OrderProcessorFactory processorFactory;

    public OrderController(OrderProcessorFactory processorFactory) {
        this.processorFactory = processorFactory;
    }

    @PostMapping("/orders")
    public String createOrder(@RequestParam String type) {
        Order order = new Order(); // Simplified
        OrderProcessTemplate processor = processorFactory.getProcessor(type);
        processor.processOrder(order);
        return "订单处理完成";
    }

    @GetMapping("/test")
    public String test(){
        return "hello world";
    }


    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        if (id <= 0) {
            // 使用默认提示文案
            throw new BizException(OrderErrorCode.ORDER_NOT_FOUND);
        }
        // 也可覆盖提示文案
        // throw new BizException(OrderErrorCode.STOCK_NOT_ENOUGH, "商品 SKU-1001 库存不足");
        return new Order();
    }
}