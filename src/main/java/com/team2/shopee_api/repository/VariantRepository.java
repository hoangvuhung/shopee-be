package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.VariantEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface VariantRepository extends CrudRepository<VariantEntity, Long> {
    Optional<VariantEntity> findById(Long id);
}
