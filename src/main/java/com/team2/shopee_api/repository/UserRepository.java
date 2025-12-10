package com.team2.shopee_api.repository;


import com.team2.shopee_api.entity.UserEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);

    @Query("select u from UserEntity u where u.username LIKE %:keyword% or u.phone LIKE %:keyword% or u.email LIKE %:keyword%")
    Optional<UserEntity> searchByKeyword(String keyword);

    @Query("select u from UserEntity u where u.phone LIKE %:phone% ")
    UserEntity searchByPhone(String phone);


}
