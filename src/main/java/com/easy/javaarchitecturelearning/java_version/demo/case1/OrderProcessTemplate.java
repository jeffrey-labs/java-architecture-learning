package com.easy.javaarchitecturelearning.java_version.demo.case1;

// 抽象模板类（不需要 @Component）
public abstract class OrderProcessTemplate {

    // 模板方法：final 禁止子类覆盖流程结构
    public final void processOrder(Order order) {
        validateOrder(order);
        deductInventory(order);
        doPayment(order);      // 抽象方法：子类实现
        doShipping(order);     // 抽象方法：子类实现
    }

    // 公共步骤（可被子类覆盖，但通常不建议）
    protected void validateOrder(Order order) {
        if (order == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("订单无效");
        }
        System.out.println("✅ 订单校验通过");
    }

    protected void deductInventory(Order order) {
        System.out.println("📦 扣减库存: " + order.getItems().size() + " 件");
    }

    // 抽象方法：由子类实现
    protected abstract void doPayment(Order order);
    protected abstract void doShipping(Order order);
}
