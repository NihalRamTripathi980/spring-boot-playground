package com.nihal.practice_35.__21.controller;

import com.nihal.practice_35.__21.dto.request.ProductDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.ProductDetailsResponseDTO;
import com.nihal.practice_35.__21.service.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class ProductController {

    private final ProductService productService;

    ProductController (ProductService productService){
        this.productService=productService;
    }


    @PostMapping(path = "/product")
    public ProductDetailsResponseDTO insertUser(@RequestBody ProductDetailsRequestDTO productDetailsRequestDTO){
        return productService.saveUser(productDetailsRequestDTO);
    }


}
