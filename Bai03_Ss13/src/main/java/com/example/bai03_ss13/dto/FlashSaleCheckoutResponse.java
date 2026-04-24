package com.example.bai03_ss13.dto;

public class FlashSaleCheckoutResponse {

    private Long orderId;
    private String message;

    public FlashSaleCheckoutResponse() {
    }

    public FlashSaleCheckoutResponse(Long orderId, String message) {
        this.orderId = orderId;
        this.message = message;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

