package com.nihal.practice_35.__21.service;

import com.nihal.practice_35.__21.dto.request.UserDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.UserDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.UserDetailsEntity;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.mapper.UserMapper;
import com.nihal.practice_35.__21.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserDetailsService {

    @Autowired
    UserDetailsRepository userDetailsRepository;


    public void saveUser(UserDetailsRequestDTO dto) {
        // This is used when we use Embeddable for Composite key
//        UserDetailsCK userDetailsCK =new UserDetailsCK();
//        userDetailsCK.setName(dto.getName());
//        userDetailsCK.setEmail(dto.getEmail());
//        UserDetailsEntity userDetails = new UserDetailsEntity();
//        userDetails.setUserDetailsCK(userDetailsCK);
//        userDetailsRepository.save(userDetails);
        UserMapper.userDetailsDTOToEntity(dto);
//        UserDetailsEntity userDetails = new UserDetailsEntity();
//        userDetails.setEmail(dto.getEmail());
//        userDetails.setName(dto.getName());
//        userDetails.setPhone(dto.getPhone());
//        userDetails.setUserAddress(UserMapper.userAddressDTOToEntity(dto.getUserAddress()));
        userDetailsRepository.save(UserMapper.userDetailsDTOToEntity(dto));

    }

    public void updateUser(Long id, UserDetailsRequestDTO dto) {

        // This is used when we use Embeddable for Composite key
       /* UserDetailsCK userDetailsCK =new UserDetailsCK();
        userDetailsCK.setName(dto.getName());
        userDetailsCK.setEmail(dto.getEmail());
        UserDetailsEntity userDetails = userDetailsRepository.findById(id).get();
        userDetails.setUserDetailsCK(userDetailsCK);
        userDetailsRepository.save(userDetails);*/

        UserDetailsEntity userDetails = userDetailsRepository.findById(id).get();
        userDetails.setEmail(dto.getEmail());
        userDetails.setName(dto.getName());
        userDetailsRepository.save(userDetails);

    }

    public List<UserDetailsResponseDTO> getAllUsers() {
        return userDetailsRepository.findAll().stream().map(UserMapper::toDTO).toList();
    }

    public UserDetailsResponseDTO getUserDetails(Long id) {
        return userDetailsRepository.findById(id).map(UserMapper::toDTO).orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND,
                "User Details Are not Available"));
    }


    @Transactional
    public void removeFirstOrder(Long userId, Long orderId) {

        UserDetailsEntity user = userDetailsRepository.findById(userId)
                .orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND,"User not found"));

        if (!user.getOrderDetailsEntity().isEmpty()) {
            user.getOrderDetailsEntity().removeIf(order->order.getId().equals(orderId));
        }
    }
}
