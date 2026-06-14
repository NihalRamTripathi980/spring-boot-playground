package com.nihal.practice_35.__21.repository;

import com.nihal.practice_35.__21.entity.OrderDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrderDetailsEntity,Long> {
}
