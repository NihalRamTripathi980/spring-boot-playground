package com.nihal.practice_35.__21.repository;

import com.nihal.practice_35.__21.entity.UserAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAddressRepository extends JpaRepository<UserAddressEntity, Long> {
}
