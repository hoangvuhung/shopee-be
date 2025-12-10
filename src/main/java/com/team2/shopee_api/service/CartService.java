package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.request.CartItemRequestDto;
import com.team2.shopee_api.dto.request.UpdateCartItemRequestDto;
import com.team2.shopee_api.dto.response.CartItemResponseDto;
import com.team2.shopee_api.dto.response.CartResponseDto;

public interface CartService {
    CartResponseDto getCart(Long cartId);

    Long addCartItems(CartItemRequestDto cartRequestDto);

    CartItemResponseDto updateCartItem(UpdateCartItemRequestDto updateCartItemRequestDto);

    Long countCartItem(Long cartId);

    void delCartItem(Long cartItemId);
}
