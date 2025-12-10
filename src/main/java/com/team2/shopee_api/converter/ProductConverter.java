package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.ProductResponseDto;
import com.team2.shopee_api.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductConverter {

    private final VariantConverter variantConverter;

    public ProductResponseDto entityToDto(ProductEntity productEntity) {

        return ProductResponseDto.builder()
                .id(productEntity.getId())
                .name(productEntity.getName())
                .price(productEntity.getPrice())
                .sold(productEntity.getSold())
                .ratings(productEntity.getRatings())
                .star(productEntity.getStar())
                .description(productEntity.getDescription())
                .thumbnail(productEntity.getThumbnail())
                .createdAt(productEntity.getCreatedAt())
                .updatedAt(productEntity.getUpdatedAt())
                .variants(variantConverter.entitiesToListDto(productEntity.getVariants()))
                .build();
    }

    public ProductResponseDto entityToSummaryProductDto(ProductEntity productEntity) {

        return ProductResponseDto.builder()
                .id(productEntity.getId())
                .name(productEntity.getName())
                .price(productEntity.getPrice())
                .thumbnail(productEntity.getThumbnail())
                .build();
    }

    public ProductResponseDto entityToCartItemProductDto(ProductEntity productEntity) {

        return ProductResponseDto.builder()
                .id(productEntity.getId())
                .name(productEntity.getName())
                .thumbnail(productEntity.getThumbnail())
                .variants(variantConverter.entitiesToListDto(productEntity.getVariants()))
                .build();
    }

    public List<ProductResponseDto> entitiesToListDto(List<ProductEntity> productEntities) {
        if (productEntities == null) {
            return new ArrayList<>();
        }

        return productEntities.stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());
    }

    public List<ProductResponseDto> entitiesToListSummaryProductDto(List<ProductEntity> productEntities) {
        if (productEntities == null) {
            return new ArrayList<>();
        }

        return productEntities.stream()
                .map(this::entityToSummaryProductDto)
                .collect(Collectors.toList());
    }

}
