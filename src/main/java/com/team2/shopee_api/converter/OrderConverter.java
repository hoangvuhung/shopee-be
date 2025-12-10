package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.OrderItemResponseDto;
import com.team2.shopee_api.dto.response.OrderResponseDto;
import com.team2.shopee_api.entity.OrderEntity;
import com.team2.shopee_api.entity.OrderItemEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderConverter {
    public OrderItemResponseDto mapToOrderItemResponseDto(OrderItemEntity orderItemEntity) {
        String size = orderItemEntity.getVariant().getSize(); // Kiểm tra getter
        String color = orderItemEntity.getVariant().getColor(); // Kiểm tra getter

        String variantName = size + " " + color; // Kết hợp size và color

        int subtotalPrice = orderItemEntity.getProduct().getPrice() * orderItemEntity.getQuantity();

        return OrderItemResponseDto.builder()
                .id(orderItemEntity.getId())
                .productName(orderItemEntity.getProduct().getName())
                .productOwner(orderItemEntity.getProduct().getOwner())
                .productPrice(orderItemEntity.getProduct().getPrice())
                .productThumbnail(orderItemEntity.getProduct().getThumbnail())
                .variantName(variantName)
                .quantity(orderItemEntity.getQuantity())
                .subtotalPrice(subtotalPrice)
                .build();
    }

    public OrderResponseDto mapToOrderResponseDto(OrderEntity orderEntity) {
        List<OrderItemResponseDto> orderItems = orderEntity.getOrderItems().stream()
                .map(this::mapToOrderItemResponseDto)
                .collect(Collectors.toList());

        int totalPrice = orderItems.stream()
                .mapToInt(OrderItemResponseDto::getSubtotalPrice)
                .sum();

        return OrderResponseDto.builder()
                .orderId(orderEntity.getId())
                .totalPrice(totalPrice)
                .orderStatus(orderEntity.getOrderStatus())
                .orderItems(orderItems)
                .build();
    }
}