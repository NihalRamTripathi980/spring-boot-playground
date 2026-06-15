package com.nihal.practice_35.__21.dto.response;

import com.nihal.practice_35.__21.entity.ProductDetailsEntity;

import java.math.BigInteger;



public class ProductDetailsResponseDTO {
    private Long productId;

    private String productName;
    private BigInteger price;
    private String type;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigInteger getPrice() {
        return price;
    }

    public void setPrice(BigInteger price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public ProductDetailsResponseDTO(ProductDetailsEntity entity) {
        this.productId=entity.getProductId();
        this.productName=entity.getProductName();
        this.price=entity.getPrice();
        this.type=entity.getType();
    }
}


