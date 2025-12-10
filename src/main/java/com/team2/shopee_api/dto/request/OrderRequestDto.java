package com.team2.shopee_api.dto.request;

import lombok.Getter;

import javax.validation.constraints.NotNull;

import java.util.List;

@Getter
public class OrderRequestDto {

    @NotNull(message = "user id is required")
    private Long userId;

    @NotNull(message = "address id is required")
    private Long addressId;

    @NotNull(message = "cart items are required")
    private List<Long> cartItems;

}
