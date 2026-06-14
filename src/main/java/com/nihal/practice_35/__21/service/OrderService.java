package com.nihal.practice_35.__21.service;


import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.mapper.OrderMapper;
import com.nihal.practice_35.__21.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    @Autowired
    OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderDetailsResponseDTO getOrderById(Long id) {
        return orderRepository.findById(id).map(OrderMapper::toResponseDTO).orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "Order is available"));
    }
}
