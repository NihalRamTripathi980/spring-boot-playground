package com.nihal.practice_35.__21.repository;

import com.nihal.practice_35.__21.entity.ProductDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  ProductRepository extends JpaRepository<ProductDetailsEntity,Long> {
}
