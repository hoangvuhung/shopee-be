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
@Table(name = "product")
public class ProductEntity extends AbstractEntity {

    @Column(name = "name_product")
    private String name;

    @Column(name = "price")
    private Integer price;

    @Column(name = "sold")
    private Integer sold;

    @Column(name = "description_product")
    private String description;

    @Column(name = "video_url")
    private String video;

    @Column(name = "thumbnail_url")
    private String thumbnail;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "ratings")
    private Integer ratings;

    @Column(name = "star")
    private Double star;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<VariantEntity> variants;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItemEntity> cartItems = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private CategoryEntity category;

    public void saveVariant(VariantEntity variant) {
        if (variant != null) {
            if (variants == null) {
                variants = new ArrayList<>();
            }
            variants.add(variant);
            variant.setProduct(this);
        }
    }

    public void saveCartItem(CartItemEntity cartItem) {
        if (cartItem != null) {
            if (cartItems == null) {
                cartItems = new ArrayList<>();
            }
            cartItems.add(cartItem);
            cartItem.setProduct(this);
        }
    }

    @Column(name = "owner")
    private String owner;

}
