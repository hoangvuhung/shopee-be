package com.team2.shopee_api.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class OrderResponseDto {
    private Long orderId;
    private int totalPrice;
    private String orderStatus;
    private List<OrderItemResponseDto> orderItems;


}
