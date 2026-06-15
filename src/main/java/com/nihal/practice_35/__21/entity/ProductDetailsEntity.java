package com.nihal.practice_35.__21.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigInteger;
import java.util.List;

@Entity
@Table(name = "product_details")
public class ProductDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long productId;

    private String productName;
    private BigInteger price;
    private String type;

    @ManyToMany(mappedBy = "productDetails")
    @JsonIgnore
    private List<OrderDetailsEntity> orders;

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

    public void setOrders(List<OrderDetailsEntity> orders) {
        this.orders = orders;
    }

    public List<OrderDetailsEntity> getOrders() {
        return orders;
    }
}
