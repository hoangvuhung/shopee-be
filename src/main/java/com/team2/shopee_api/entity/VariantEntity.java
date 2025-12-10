package com.team2.shopee_api.entity;

import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "variant")
public class VariantEntity extends AbstractEntity {

    @Column(name = "color")
    private String color;

    @Column(name = "size")
    private String size;

    @Column(name = "image_url")
    private String image;

    @Column(name = "quantity_variant")
    private int quantity;

    @ManyToOne()
    @JoinColumn(name = "product_id")
    private ProductEntity product;

    @OneToMany(mappedBy = "variant", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItemEntity> cartItems;

    public void saveCartItem(CartItemEntity cartItem) {
        if (cartItem != null) {
            if (cartItems == null) {
                cartItems = new ArrayList<>();
            }
            cartItems.add(cartItem);
            cartItem.setVariant(this);
        }
    }

    public void removeCartItem(CartItemEntity cartItem) {
        if (cartItem != null) {
            cartItems.remove(cartItem);
        }
    }


}
