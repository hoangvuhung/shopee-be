package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.request.CartItemRequestDto;
import com.team2.shopee_api.dto.response.CartItemResponseDto;
import com.team2.shopee_api.entity.CartItemEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartItemConverter {

    private final ProductConverter productConverter;
    private final VariantConverter variantConverter;


    public CartItemResponseDto entityToDto(CartItemEntity cartItemEntity) {

        return CartItemResponseDto.builder()
                .id(cartItemEntity.getId())
                .amount(cartItemEntity.getAmount())
                .unitPrice(cartItemEntity.getUnitPrice())
                .product(productConverter.entityToCartItemProductDto(cartItemEntity.getProduct()))
                .variant(variantConverter.entityToDto(cartItemEntity.getVariant()))
                .quantity(cartItemEntity.getQuantity())
                .build();
    }

    public List<CartItemResponseDto> entitiesToListDto(List<CartItemEntity> cartItemEntities) {
        List<CartItemResponseDto> result = new ArrayList<>();
        cartItemEntities.forEach(entity -> result.add(this.entityToDto(entity)));

        return result;
    }

    public CartItemEntity dtoToEntity(CartItemRequestDto cartItemRequestDto) {


        return CartItemEntity.builder()
                .unitPrice(cartItemRequestDto.getUnitPrice())
                .quantity(cartItemRequestDto.getQuantity())
                .build();
    }
}
