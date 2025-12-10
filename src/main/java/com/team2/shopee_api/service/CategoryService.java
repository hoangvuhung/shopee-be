package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.response.CategoryResponseDto;
import com.team2.shopee_api.entity.CategoryEntity;

import java.util.List;


public interface CategoryService {
    List<CategoryResponseDto> findAllCategories();
}
