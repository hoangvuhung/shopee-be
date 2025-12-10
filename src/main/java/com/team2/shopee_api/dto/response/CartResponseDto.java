package com.team2.shopee_api.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
public class CartResponseDto {

    private List<CartItemResponseDto> cartItems = new ArrayList<CartItemResponseDto>();
}
