package com.team2.shopee_api.entity;

import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "order_table")
public class OrderEntity extends AbstractEntity{

    @Column(name = "total_price")
    private int totalPrice;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne()
    @JoinColumn(name = "address_id")
    private AddressEntity address;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItemEntity> cartItemEntityList = new ArrayList<>();

    public void saveCartItem(CartItemEntity cartItemEntity){
        if(cartItemEntity != null){
            if(cartItemEntityList == null) {
                cartItemEntityList = new ArrayList<>();
            }
            cartItemEntityList.add(cartItemEntity);
            cartItemEntity.setOrder(this);
        }
    }
    @OneToMany(mappedBy = "orderEntity", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItemEntity> orderItems = new ArrayList<>();

    @Column(name = "order_status")
    private String orderStatus;
}
