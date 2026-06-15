package com.nihal.practice_35.__21.mapper;

import com.nihal.practice_35.__21.dto.request.ProductDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.ProductDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.ProductDetailsEntity;

public class ProductMapper {
    /*public static ProductDetailsResponseDTO toResponseDTO(ProductDetailsEntity entity) {
        return new ProductDetailsResponseDTO(entity);
    }*/

    public static ProductDetailsEntity toEntity(
            ProductDetailsRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        ProductDetailsEntity entity = new ProductDetailsEntity();
        entity.setProductId(dto.getProductId());
        entity.setProductName(dto.getProductName());
        entity.setPrice(dto.getPrice());
        entity.setType(dto.getType());

        return entity;
    }
}
