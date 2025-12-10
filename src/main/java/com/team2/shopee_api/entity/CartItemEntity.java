package com.team2.shopee_api.entity;


import lombok.*;

import javax.persistence.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cart_item")
public class CartItemEntity extends AbstractEntity{

    @Column(name = "unit_price")
    private int unitPrice;

    @Column(name = "amount")
    private int amount;

    @Column(name = "quantity")
    private int quantity;

    @ManyToOne
    @JoinColumn(name="variant_id")
    private VariantEntity variant;

    @ManyToOne
    @JoinColumn(name="cart_id")
    private CartEntity cart;

    @ManyToOne
    @JoinColumn(name="product_id")
    private ProductEntity product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="order_id")
    private OrderEntity order;

}
