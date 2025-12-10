package com.team2.shopee_api.dto.request;

import lombok.Getter;

import javax.validation.constraints.NotBlank;

@Getter
public class UpdateCartItemRequestDto {
    @NotBlank(message = "cart item id is required")
    public long cartItemId;
    public Integer quantity;
    public Long variantId;
}
