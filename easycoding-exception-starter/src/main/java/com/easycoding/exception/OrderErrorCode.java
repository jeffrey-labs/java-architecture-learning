package com.easycoding.exception;

public enum OrderErrorCode implements ErrorCode {
    //    ORDER_NOT_FOUND("ORD_404", "Order not found");
    ORDER_NOT_FOUND("ORDER_404", "订单不存在", 404),
    STOCK_NOT_ENOUGH("ORDER_409", "库存不足", 409);

    private final String code;
    private final String message;
    private final int httpStatus;

    OrderErrorCode(String code, String message, int httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public int getHttpStatus() {
        return httpStatus;
    }
}