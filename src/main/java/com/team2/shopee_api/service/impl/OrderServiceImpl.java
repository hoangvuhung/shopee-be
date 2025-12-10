package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.dto.request.OrderRequestDto;
import com.team2.shopee_api.dto.response.OrderResponseDto;
import com.team2.shopee_api.entity.AddressEntity;
import com.team2.shopee_api.entity.CartItemEntity;
import com.team2.shopee_api.entity.OrderEntity;
import com.team2.shopee_api.entity.OrderItemEntity;
import com.team2.shopee_api.entity.UserEntity;
import com.team2.shopee_api.exception.ResourceNotFoundException;
import com.team2.shopee_api.repository.AddressRepository;
import com.team2.shopee_api.repository.CartItemRepository;
import com.team2.shopee_api.repository.OrderRepository;
import com.team2.shopee_api.repository.UserRepository;
import com.team2.shopee_api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    @Override
    public OrderResponseDto createOrderPayment(OrderRequestDto orderRequestDto) {
        // Tính tổng tiền của đơn hàng dựa trên các CartItem
        int totalPrice = orderRequestDto.getCartItems()
                .stream()
                .map(id -> cartItemRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Cart item not found")))
                .mapToInt(cartItem -> cartItem.getQuantity() * cartItem.getUnitPrice())
                .sum();

        // Lấy danh sách CartItem từ database và chuyển đổi sang List
        Iterable<CartItemEntity> iterableCartItems = cartItemRepository.findAllById(orderRequestDto.getCartItems());
        List<CartItemEntity> cartItems = StreamSupport
                .stream(iterableCartItems.spliterator(), false)
                .collect(Collectors.toList());

        if (cartItems.size() != orderRequestDto.getCartItems().size()) {
            throw new ResourceNotFoundException("Some cart items were not found");
        }

        // Lấy thông tin user từ database
        UserEntity user = userRepository.findById(orderRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + orderRequestDto.getUserId()));

        // Lấy thông tin địa chỉ từ database
        AddressEntity address = addressRepository.findById(orderRequestDto.getAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + orderRequestDto.getAddressId()));

        // Tạo đối tượng OrderEntity mới
        OrderEntity order = OrderEntity.builder()
                .user(user)
                .address(address)
                .totalPrice(totalPrice)
                .orderStatus("Awaiting Payment") // Giá trị mặc định cho orderStatus
                .build();

        // Kiểm tra nếu danh sách orderItems chưa khởi tạo, thì khởi tạo nó
        if (order.getOrderItems() == null) {
            order.setOrderItems(new ArrayList<>()); // Khởi tạo danh sách để tránh NullPointerException
        }

        // Chuyển đổi từng CartItem thành OrderItemEntity và gắn vào OrderEntity
        cartItems.forEach(cartItem -> {
            OrderItemEntity orderItem = OrderItemEntity.builder()
                    .product(cartItem.getProduct())
                    .variant(cartItem.getVariant())
                    .quantity(cartItem.getQuantity())
                    .subtotalPrice(cartItem.getQuantity() * cartItem.getUnitPrice())
                    .orderEntity(order) // Gắn OrderEntity vào OrderItem
                    .build();

            // Thêm orderItem vào danh sách của OrderEntity
            order.getOrderItems().add(orderItem);
        });

        // Lưu OrderEntity cùng với các OrderItemEntity liên quan
        OrderEntity savedOrder = orderRepository.save(order);

        // Trả về thông tin response
        return OrderResponseDto.builder()
                .orderId(savedOrder.getId())
                .build();
    }
}
