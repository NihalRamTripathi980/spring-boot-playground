package com.nihal.practice_35.__21.mapper;


import com.nihal.practice_35.__21.dto.request.OrderDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.request.UserAddressRequestDTO;
import com.nihal.practice_35.__21.dto.request.UserDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.dto.response.UserAddressResponseDTO;
import com.nihal.practice_35.__21.dto.response.UserDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.OrderDetailsEntity;
import com.nihal.practice_35.__21.entity.UserAddressEntity;
import com.nihal.practice_35.__21.entity.UserDetailsEntity;

import java.util.Collections;
import java.util.List;

public class UserMapper {

    public static UserDetailsResponseDTO toDTO(UserDetailsEntity entity){
        return new UserDetailsResponseDTO(entity);
    }

    public static UserDetailsEntity userDetailsDTOToEntity(UserDetailsRequestDTO dto){
        if (dto == null) {
            return null;
        }
        UserDetailsEntity entity = new UserDetailsEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setUserAddress(userAddressDTOToEntity(dto.getUserAddress()));
        entity.setOrderDetailsEntity(toOrderDetailsEntities(dto.getOrderDetails()));
        return entity;
    }

    public static UserAddressResponseDTO userAddressEntityToDTO(UserAddressEntity entity){
        if (entity == null) {
            return null;
        }
        return new UserAddressResponseDTO(entity);
    }

    public static UserAddressEntity userAddressDTOToEntity(
            UserAddressRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        UserAddressEntity entity = new UserAddressEntity();
        entity.setId(dto.getId());
        entity.setStreet(dto.getStreet());
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setCountry(dto.getCountry());
        entity.setPinCode(dto.getPinCode());
        entity.setUserDetails(userDetailsDTOToEntity(dto.getUserDetailsRequestDTO()));

        return entity;
    }

    public static  List<OrderDetailsResponseDTO> orderDetailsEntityToDTO(List<OrderDetailsEntity> entity){
        if (entity == null) {
            return null;
        }
        return entity.stream().map(OrderDetailsResponseDTO::new).toList();
    }


    public static List<OrderDetailsEntity> toOrderDetailsEntities(
            List<OrderDetailsRequestDTO> dtos) {

        if (dtos == null) {
            return Collections.emptyList();
        }

        return dtos.stream()
                .map(OrderMapper::toEntity)
                .toList();
    }
}