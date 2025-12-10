package com.team2.shopee_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.team2.shopee_api.entity.CartEntity;
import com.team2.shopee_api.entity.ProductEntity;
import com.team2.shopee_api.entity.VariantEntity;
import lombok.Builder;
import lombok.Getter;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CartItemResponseDto {

    private Long id;

    private Integer unitPrice;

    private Integer amount;

    private Integer quantity;

    private VariantResponseDto variant;

    private ProductResponseDto product;

}
