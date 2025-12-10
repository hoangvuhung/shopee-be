package com.team2.shopee_api.service;


import com.team2.shopee_api.dto.response.PageResponseDto;
import com.team2.shopee_api.dto.response.ProductResponseDto;
import org.springframework.data.domain.Pageable;


public interface ProductService {
    PageResponseDto<ProductResponseDto> getProductsByCategoryId(Long categoryId, Pageable pageable);

    ProductResponseDto getProductDetailsById(Long productId);

    PageResponseDto<ProductResponseDto> getProducts(Pageable pageable);
}
