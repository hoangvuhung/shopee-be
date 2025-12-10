package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.CartResponseDto;
import com.team2.shopee_api.entity.CartEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartConverter {

    private final CartItemConverter cartItemConverter;

    public CartResponseDto entityToDto(CartEntity cartEntity) {
        return CartResponseDto.builder()
                .cartItems(cartItemConverter.entitiesToListDto(cartEntity.getCartItems()))
                .build();
    }
}
