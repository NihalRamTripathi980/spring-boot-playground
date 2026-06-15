package com.nihal.practice_35.__21.service;


import com.nihal.practice_35.__21.dto.request.OrderDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.OrderDetailsEntity;
import com.nihal.practice_35.__21.entity.ProductDetailsEntity;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.mapper.OrderMapper;
import com.nihal.practice_35.__21.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;


    OrderService(OrderRepository orderRepository, ProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    public OrderDetailsResponseDTO getOrderById(Long id) {
        return orderRepository.findById(id).map(OrderMapper::toResponseDTO).orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "Order is available"));
    }

    public OrderDetailsResponseDTO saveOrder(
            OrderDetailsRequestDTO request) {

        OrderDetailsEntity order =
                OrderMapper.toEntity(request);

        List<ProductDetailsEntity> products =
                request.getOrderProducts()
                        .stream()
                        .map(dto ->
                                productService.getProductEntityById(
                                        dto.getProductId()))
                        .toList();

        order.setProductDetails(products);

        OrderDetailsEntity savedOrder =
                orderRepository.save(order);

        return new OrderDetailsResponseDTO(savedOrder);
    }
}
