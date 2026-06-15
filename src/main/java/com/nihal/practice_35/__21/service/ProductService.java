package com.nihal.practice_35.__21.service;

import com.nihal.practice_35.__21.dto.request.ProductDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.ProductDetailsResponseDTO;
import com.nihal.practice_35.__21.entity.ProductDetailsEntity;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.mapper.ProductMapper;
import com.nihal.practice_35.__21.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDetailsResponseDTO saveUser(ProductDetailsRequestDTO requestDTO) {
      ProductDetailsEntity productDetails= productRepository.save(ProductMapper.toEntity(requestDTO));
        return new ProductDetailsResponseDTO(productDetails);
    }

    public ProductDetailsResponseDTO getProductDetailsById(Long id) {
        ProductDetailsEntity productDetails= productRepository.findById(id).orElseThrow(()->new CustomException(HttpStatus.NOT_FOUND,"Product Not found"));
        return new ProductDetailsResponseDTO(productDetails);
    }

    public ProductDetailsEntity getProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new CustomException(
                        HttpStatus.NOT_FOUND,
                        "Product Not found"));
    }
}
