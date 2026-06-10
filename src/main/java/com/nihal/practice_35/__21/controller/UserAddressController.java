package com.nihal.practice_35.__21.controller;


import com.nihal.practice_35.__21.dto.response.UserAddressResponseDTO;
import com.nihal.practice_35.__21.service.UserAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class UserAddressController {

    @Autowired
    UserAddressService userAddressService;

    @GetMapping(value = "/getUserAddres/{id}")
    public UserAddressResponseDTO getUserAddress(@PathVariable Long id){
       return userAddressService.getUserAddress(id);
    }
}
