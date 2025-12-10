package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.response.OrderResponseDto;

import java.util.List;

public interface OrderItemService {
    List<OrderResponseDto> getAllOrdersByUser(Long userId);
    List<OrderResponseDto> getOrderItemsByUserAndStatus(Long userId, String status);
}
