package com.team2.shopee_api.service;


import com.team2.shopee_api.dto.request.OrderRequestDto;
import com.team2.shopee_api.dto.response.OrderResponseDto;

public interface OrderService {

    OrderResponseDto createOrderPayment(OrderRequestDto orderRequestDto);

}
