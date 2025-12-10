package com.team2.shopee_api.repository;


import com.team2.shopee_api.entity.OrderEntity;
import com.team2.shopee_api.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Arrays;
import java.util.List;

public interface OrderRepository extends CrudRepository<OrderEntity, Long> {
    List<OrderEntity> findByUser_Id(Long userId);
    List<OrderEntity> findByUser_IdAndOrderStatus(Long userId, String orderStatus);
}
