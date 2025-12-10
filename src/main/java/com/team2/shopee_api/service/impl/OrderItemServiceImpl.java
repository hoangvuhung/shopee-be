package com.team2.shopee_api.service.impl;
import com.team2.shopee_api.converter.OrderConverter;
import com.team2.shopee_api.dto.response.OrderResponseDto;
import com.team2.shopee_api.repository.OrderRepository;
import com.team2.shopee_api.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemServiceImpl implements OrderItemService {


    private final OrderRepository orderRepository;
    private final OrderConverter orderConverter;

    @Autowired
    public OrderItemServiceImpl(OrderRepository orderRepository, OrderConverter orderConverter) {
        this.orderRepository = orderRepository;
        this.orderConverter = orderConverter;
    }

    @Override
    public List<OrderResponseDto> getAllOrdersByUser(Long userId) {
        return orderRepository.findByUser_Id(userId).stream()
                .map(orderConverter::mapToOrderResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponseDto> getOrderItemsByUserAndStatus(Long userId, String status) {
        return orderRepository.findByUser_IdAndOrderStatus(userId, status).stream()
                .map(orderConverter::mapToOrderResponseDto)
                .collect(Collectors.toList());
    }


}
