package com.nihal.practice_35.__21.service;

import com.nihal.practice_35.__21.dto.response.UserAddressResponseDTO;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.mapper.UserMapper;
import com.nihal.practice_35.__21.repository.UserAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserAddressService {

    @Autowired
    UserAddressRepository userAddressRepository;

    public UserAddressResponseDTO getUserAddress(Long id){
        return userAddressRepository.findById(id)
                .map(UserMapper::userAddressEntityToDTO)
                .orElseThrow(() ->
                        new CustomException(HttpStatus.OK,"User not found"));
     //   return UserMapper.userAddressEntityToDTO(userAddressRepository.findById(id).get());
    }
}
