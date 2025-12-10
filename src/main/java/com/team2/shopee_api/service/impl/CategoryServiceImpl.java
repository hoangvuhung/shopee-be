package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.CategoryConverter;
import com.team2.shopee_api.dto.response.CategoryResponseDto;
import com.team2.shopee_api.entity.CategoryEntity;
import com.team2.shopee_api.repository.CategoryRepository;
import com.team2.shopee_api.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryConverter categoryConverter;

    @Override
    public List<CategoryResponseDto> findAllCategories() {
        List<CategoryEntity> categoryEntities = (List<CategoryEntity>) categoryRepository.findAll();
        return categoryConverter.entitiesToListDto(categoryEntities);
    }
}
