package com.nihal.practice_35.__21.dto.response;

import com.nihal.practice_35.__21.entity.OrderDetailsEntity;

public class OrderDetailsResponseDTO {

    public OrderDetailsResponseDTO(OrderDetailsEntity entity) {
        this.id=entity.getId();
        this.productName=entity.getProductName();
    }

    private Long id;

    private String productName;
    private String productType;

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
