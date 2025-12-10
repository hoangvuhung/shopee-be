package com.team2.shopee_api.controller;


import com.team2.shopee_api.dto.response.OrderItemResponseDto;
import com.team2.shopee_api.dto.response.OrderResponseDto;
import com.team2.shopee_api.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("/order-items")
@RequiredArgsConstructor
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // API để lấy tất cả các sản phẩm
    @GetMapping("/user/{user-id}")
    public List<OrderResponseDto> getAllOrdersByUser(@PathVariable("user-id") Long userId) {
        return orderItemService.getAllOrdersByUser(userId);
    }

//     API để lấy các sản phẩm theo trạng thái
    @GetMapping("/user/{user-id}/status/{status}")
    public List<OrderResponseDto> getOrderItemsByStatus(@PathVariable("user-id") Long userId, @PathVariable("status") String status) {
        return orderItemService.getOrderItemsByUserAndStatus(userId, status);
}
}

