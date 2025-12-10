package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.CartEntity;
import com.team2.shopee_api.entity.CartItemEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CartRepository extends CrudRepository<CartEntity, Long> {

    CartEntity findCartEntitiesByUserId(Long userId);
}
