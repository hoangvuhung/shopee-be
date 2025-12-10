package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.OrderItemEntity;
import org.springframework.data.repository.CrudRepository;


public interface OrderItemRepository extends CrudRepository<OrderItemEntity,Long> {

}
