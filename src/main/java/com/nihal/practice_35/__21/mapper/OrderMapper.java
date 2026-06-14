package com.nihal.practice_35.__21.mapper;

import com.nihal.practice_35.__21.dto.request.OrderDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.dto.response.UserDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.OrderDetailsEntity;
import com.nihal.practice_35.__21.entity.UserDetailsEntity;

public class OrderMapper {

    public static OrderDetailsResponseDTO toResponseDTO(OrderDetailsEntity entity){
        return new OrderDetailsResponseDTO(entity);
    }

    public static OrderDetailsEntity toEntity(
            OrderDetailsRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        OrderDetailsEntity entity = new OrderDetailsEntity();
        entity.setProductName(dto.getProductName());

        return entity;
    }
}
