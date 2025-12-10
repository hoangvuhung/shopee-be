package com.team2.shopee_api.dto.request;

import lombok.Getter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Getter
public class CartItemRequestDto {

    @NotBlank(message = "Cart id is required")
    public long cartId;

    @NotBlank(message = "Product id is required")
    public long productId;

    @NotBlank(message = "variant id is required")
    public long variantId;

    @Min(value = 0, message = "Unit price must be greater than or equal to zero")
    public int unitPrice;

    @Min(value = 1, message = "Quantity must be greater than  to zero")
    public int quantity;

}
