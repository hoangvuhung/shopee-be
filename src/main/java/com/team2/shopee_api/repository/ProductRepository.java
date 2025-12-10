package com.team2.shopee_api.repository;

import com.team2.shopee_api.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;


public interface ProductRepository extends CrudRepository<ProductEntity, Long> {

    Optional<ProductEntity> findById(Long id);

//    @Query("SELECT p FROM ProductEntity p WHERE p.category.id = :categoryId")
    Page<ProductEntity> findProductEntitiesByCategoryId( Long categoryId, Pageable pageable);
    Page<ProductEntity> findAll(  Pageable pageable);

}
