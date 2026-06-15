package com.nihal.practice_35.__21.dto.request;

import java.util.List;

public class OrderDetailsRequestDTO {

    private int orderId;

    private List<OrderProductRequestDTO> orderProducts;

    public List<OrderProductRequestDTO> getOrderProducts() {
        return orderProducts;
    }

    public void setOrderProducts(List<OrderProductRequestDTO> orderProducts) {
        this.orderProducts = orderProducts;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
}
