package com.nihal.practice_35.__21.dto.request;

import java.util.List;

public class UserDetailsRequestDTO {

    private Long id;
    private String name;
    private  String email;
    private String phone;
    private UserAddressRequestDTO userAddress;
    private List<OrderDetailsRequestDTO> orderDetails;

    public List<OrderDetailsRequestDTO> getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(List<OrderDetailsRequestDTO> orderDetails) {
        this.orderDetails = orderDetails;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public UserAddressRequestDTO getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddressRequestDTO userAddress) {
        this.userAddress = userAddress;
    }
}
