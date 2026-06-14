package com.nihal.practice_35.__21.controller;


import com.nihal.practice_35.__21.dto.response.OrderDetailsResponseDTO;
import com.nihal.practice_35.__21.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order/")
public class OrderController {


    private final OrderService orderService;

    OrderController(OrderService orderService){
       this.orderService= orderService;
    }

    @GetMapping(value = "/getDetails/{id}")
    public OrderDetailsResponseDTO getOrderDetailsById(@PathVariable Long id){
       return orderService.getOrderById(id);
    }


}
