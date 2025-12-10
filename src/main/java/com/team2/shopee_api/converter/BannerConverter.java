package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.response.BannerResponseDto;
import com.team2.shopee_api.dto.response.CategoryResponseDto;
import com.team2.shopee_api.entity.BannerEntity;
import com.team2.shopee_api.entity.CategoryEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BannerConverter {
    public BannerResponseDto entityToDto(BannerEntity bannerEntity) {
        BannerResponseDto bannerResponseDto = new BannerResponseDto();
        bannerResponseDto.setId(bannerEntity.getId());
        bannerResponseDto.setImages(bannerEntity.getImages());
        return bannerResponseDto;
    }
}
