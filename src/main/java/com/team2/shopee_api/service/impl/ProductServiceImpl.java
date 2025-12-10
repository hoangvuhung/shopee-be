package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.ProductConverter;
import com.team2.shopee_api.dto.response.PageResponseDto;
import com.team2.shopee_api.dto.response.ProductResponseDto;
import com.team2.shopee_api.entity.ProductEntity;
import com.team2.shopee_api.repository.ProductRepository;
import com.team2.shopee_api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;
    private final ProductConverter productConverter;

    private PageResponseDto<ProductResponseDto> getProductResponseDtoPageResponseDto(Page<ProductEntity> page) {
        PageResponseDto<ProductResponseDto> pageResponseDto = new PageResponseDto<>();
        pageResponseDto.setTotalPageCount(page.getTotalPages());
        pageResponseDto.setPageSize(page.getSize());
        pageResponseDto.setContent(productConverter.entitiesToListSummaryProductDto(page.getContent()));
        pageResponseDto.setCurrentPageIndex(page.getNumber());
        pageResponseDto.setTotalItemCount(page.getTotalElements());
        pageResponseDto.setCurrentPageItemCount(page.getNumberOfElements());

        return pageResponseDto;
    }

    @Override
    public PageResponseDto<ProductResponseDto> getProductsByCategoryId(Long categoryId, Pageable pageable) {
        Page<ProductEntity> page = productRepository.findProductEntitiesByCategoryId(categoryId, pageable);
        return getProductResponseDtoPageResponseDto(page);

    }

    @Override
    public ProductResponseDto getProductDetailsById(Long productId) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));
        return productConverter.entityToDto(product);
    }

    @Override
    public PageResponseDto<ProductResponseDto> getProducts(Pageable pageable) {

        Page<ProductEntity> page = productRepository.findAll(pageable);
        return getProductResponseDtoPageResponseDto(page);
    }
}
