package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.VariantResponseDto;
import com.team2.shopee_api.entity.VariantEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VariantConverter {

    public VariantResponseDto entityToDto(VariantEntity variantEntity) {
        return VariantResponseDto.builder()
                .id(variantEntity.getId())
                .color(variantEntity.getColor())
                .size(variantEntity.getSize())
                .image(variantEntity.getImage())
                .quantity(variantEntity.getQuantity())
                .build();
    }

    public List<VariantResponseDto> entitiesToListDto(List<VariantEntity> variantEntities) {
        List<VariantResponseDto> variantResponseDtoList = new ArrayList<>();
        variantEntities.forEach(variantEntity -> variantResponseDtoList.add(this.entityToDto(variantEntity)));
        return variantResponseDtoList;
    }
}
