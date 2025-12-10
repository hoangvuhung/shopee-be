package com.team2.shopee_api.controller;


import com.team2.shopee_api.dto.request.OrderRequestDto;

import com.team2.shopee_api.dto.response.OrderResponseDto;

import com.team2.shopee_api.dto.response.ResponseSuccess;
import com.team2.shopee_api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/order")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/payment")

    public ResponseSuccess<OrderResponseDto> orderPayment(@RequestBody OrderRequestDto orderRequestDto) {

        return new ResponseSuccess<>(HttpStatus.CREATED.value(), "Order payment successfully", orderService.createOrderPayment(orderRequestDto));
    }
}
