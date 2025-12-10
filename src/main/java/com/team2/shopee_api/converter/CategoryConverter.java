package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.CategoryResponseDto;
import com.team2.shopee_api.entity.CategoryEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryConverter {
    public CategoryResponseDto entityToDto(CategoryEntity categoryEntity) {
        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.setId(categoryEntity.getId());
        categoryResponseDto.setName(categoryEntity.getName());
        categoryResponseDto.setImages(categoryEntity.getImages());
        return categoryResponseDto;
    }

    public List<CategoryResponseDto> entitiesToListDto(List<CategoryEntity> categoryEntityList) {
        List<CategoryResponseDto> listCategoryResponseDto = new ArrayList<>();

        categoryEntityList.forEach(categoryEntity -> listCategoryResponseDto.add(this.entityToDto(categoryEntity)));
        return listCategoryResponseDto;
    }
}
