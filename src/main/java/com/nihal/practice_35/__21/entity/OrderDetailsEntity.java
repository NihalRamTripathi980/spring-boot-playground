package com.nihal.practice_35.__21.entity;


import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

import java.util.List;

@Table(name = "order_details")
@Entity
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
public class OrderDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    @ManyToOne
    @JoinColumn(name = "user_id_owning_fk",referencedColumnName = "id")
    private UserDetailsEntity userDetails; // One-To-Many and Many-To-One Bidirectional

    @ManyToOne(cascade = CascadeType.ALL)   // Many to One Unidirectional
    @JoinColumn(name = "user_address_owing_fk",referencedColumnName = "user_address_id")
    private UserAddressEntity userAddress;



    @ManyToMany
    @JoinTable(
     name = "order_product",
            joinColumns = @JoinColumn(name = "order_id"),// Foreign key for OrderDetails
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private List<ProductDetailsEntity> productDetails;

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

    public void setUserDetails(UserDetailsEntity userDetails) {
        this.userDetails = userDetails;
    }

    public UserDetailsEntity getUserDetails() {
        return userDetails;
    }

    public UserAddressEntity getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddressEntity userAddress) {
        this.userAddress = userAddress;
    }

    public List<ProductDetailsEntity> getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(List<ProductDetailsEntity> productDetails) {
        this.productDetails = productDetails;
    }
}
