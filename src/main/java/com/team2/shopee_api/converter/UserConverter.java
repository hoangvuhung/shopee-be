package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.UserResponseDto;
import com.team2.shopee_api.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserConverter {


    private final AddressConverter addressConverter;

    public UserResponseDto convertUserEntityToDto(UserEntity userEntity) {

        return UserResponseDto.builder()
                .id(userEntity.getId())
                .userName(userEntity.getUsername())
                .build();
    }

    public UserResponseDto convertUserEntityToInfoDto(UserEntity userEntity) {
        return UserResponseDto.builder()
                .userName(userEntity.getUsername())
                .id(userEntity.getId())
                .phoneNumber(userEntity.getPhone())
                .addresses(addressConverter.entitiesToListDto(userEntity.getAddressEntities()))
                .build();

    }
}
