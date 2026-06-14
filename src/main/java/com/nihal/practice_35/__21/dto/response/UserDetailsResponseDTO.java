package com.nihal.practice_35.__21.dto.response;

import com.nihal.practice_35.__21.entity.UserDetailsEntity;
import com.nihal.practice_35.__21.mapper.OrderMapper;
import com.nihal.practice_35.__21.mapper.UserMapper;

import java.util.List;

public class UserDetailsResponseDTO {


    private Long id;
    private String name;
    private String email;
    private String phone;
    private UserAddressResponseDTO userAddressResponseDTO;
    private List<OrderDetailsResponseDTO> orderDetails;

    public List<OrderDetailsResponseDTO> getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(List<OrderDetailsResponseDTO> orderDetails) {
        this.orderDetails = orderDetails;
    }

    public UserDetailsResponseDTO(UserDetailsEntity userDetailsEntity){
        this.id=userDetailsEntity.getId();
        this.name=userDetailsEntity.getName();
        this.email=userDetailsEntity.getEmail();
        this.phone=userDetailsEntity.getPhone();
        this.userAddressResponseDTO= UserMapper.userAddressEntityToDTO(userDetailsEntity.getUserAddress());
        this.orderDetails= UserMapper.orderDetailsEntityToDTO(userDetailsEntity.getOrderDetailsEntity());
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

    public UserAddressResponseDTO getUserAddressResponseDTO() {
        return userAddressResponseDTO;
    }

    public void setUserAddressResponseDTO(UserAddressResponseDTO userAddressResponseDTO) {
        this.userAddressResponseDTO = userAddressResponseDTO;
    }
}
