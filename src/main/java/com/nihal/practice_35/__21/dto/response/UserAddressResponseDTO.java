package com.nihal.practice_35.__21.dto.response;

import com.nihal.practice_35.__21.entity.UserAddressEntity;

public class UserAddressResponseDTO {

    private Long id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String pinCode;


    public UserAddressResponseDTO(UserAddressEntity userAddress) {
        this.id = userAddress.getId();
        this.street = userAddress.getStreet();
        this.city = userAddress.getCity();
        this.state = userAddress.getState();
        this.country = userAddress.getCountry();
        this.pinCode = userAddress.getPinCode();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

}
