package com.easy.javaarchitecturelearning.java_version.demo.case1;

import org.springframework.stereotype.Service;

@Service
@OrderType("NORMAL") // Custom annotation used to distinguish types (optional)
public class NormalOrderProcessor extends OrderProcessTemplate {

    @Override
    protected void doPayment(Order order) {
        System.out.println("💳 普通支付：调用微信/支付宝");
    }

    @Override
    protected void doShipping(Order order) {
        System.out.println("🚚 普通发货：使用顺丰快递");
    }
}