package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.AddressEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AddressRepository extends CrudRepository<AddressEntity, Long> {
    List<AddressEntity> findByUserId(Long userId);
}
