package com.team2.shopee_api.entity;

import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cart")
public class CartEntity extends AbstractEntity{

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @OneToMany(mappedBy ="cart")
    private List<CartItemEntity> cartItems;


    public void saveCartItem(CartItemEntity cartItemEntity){
        if(cartItemEntity != null){
            if(cartItems == null) {
                cartItems = new ArrayList<>();
            }
            cartItems.add(cartItemEntity);
            cartItemEntity.setCart(this);
        }
    }

}
