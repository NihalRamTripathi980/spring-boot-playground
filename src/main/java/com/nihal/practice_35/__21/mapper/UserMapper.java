package com.nihal.practice_35.__21.mapper;


import com.nihal.practice_35.__21.dto.response.UserDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.UserDetailsEntity;

public class UserMapper {

    public static UserDetailsResponseDTO toDTO(UserDetailsEntity entity){
        return new UserDetailsResponseDTO(entity);
    }
}