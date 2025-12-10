package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.CartItemEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CartItemRepository extends CrudRepository<CartItemEntity, Long> {
    Optional<CartItemEntity> findById(long id);

    Long countByCartId(Long id);

}
