package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.response.PageResponseDto;
import com.team2.shopee_api.dto.response.ProductResponseDto;
import com.team2.shopee_api.dto.response.ResponseSuccess;
import com.team2.shopee_api.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000")
@Slf4j
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{category_id}")
    public ResponseSuccess<PageResponseDto<ProductResponseDto>> getProductsByCategory(@PathVariable(value = "category_id") Long categoryId,
                                                                                      @PageableDefault(page = 0, size = 10, sort = "id",
                                                                                              direction = Sort.Direction.ASC) Pageable pageable) {
        log.info("categoryId={}", categoryId);
        PageResponseDto<ProductResponseDto> products = productService.getProductsByCategoryId(categoryId, pageable);

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Get products by category successfully", products);

    }

    @GetMapping("/product-details/{product-id}")
    public ResponseSuccess<ProductResponseDto> getProductDetailsById(@PathVariable(value = "product-id") Long productId) {
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Product Details successfully", productService.getProductDetailsById(productId));
    }

    @GetMapping("/")
    public ResponseSuccess<PageResponseDto<ProductResponseDto>> getProducts(
            @PageableDefault(page = 0, size = 20, sort = "id",
                    direction = Sort.Direction.ASC) Pageable pageable) {

        PageResponseDto<ProductResponseDto> products = productService.getProducts(pageable);

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Get products successfully", products);

    }

}
