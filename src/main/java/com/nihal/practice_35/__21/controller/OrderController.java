package com.nihal.practice_35.__21.controller;


import com.nihal.practice_35.__21.dto.request.OrderDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.request.ProductDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.OrderDetailsEntity;
import com.nihal.practice_35.__21.entity.ProductDetailsEntity;
import com.nihal.practice_35.__21.mapper.ProductMapper;
import com.nihal.practice_35.__21.service.OrderService;
import com.nihal.practice_35.__21.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/order/")
public class OrderController {


    private final OrderService orderService;
    private final ProductService productService;

    OrderController(OrderService orderService,ProductService productService){
       this.orderService= orderService;
       this.productService=productService;
    }

    @GetMapping(value = "/getDetails/{id}")
    public OrderDetailsResponseDTO getOrderDetailsById(@PathVariable Long id){
       return orderService.getOrderById(id);
    }

    @PostMapping(path = "/order")
    public OrderDetailsResponseDTO insertOrder(@RequestBody OrderDetailsRequestDTO orderDetailsRequestDTO){
        return orderService.saveOrder(orderDetailsRequestDTO);
    }


}
