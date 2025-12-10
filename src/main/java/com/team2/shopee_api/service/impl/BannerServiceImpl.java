package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.BannerConverter;
import com.team2.shopee_api.dto.response.BannerResponseDto;
import com.team2.shopee_api.entity.BannerEntity;
import com.team2.shopee_api.repository.BannerRepository;
import com.team2.shopee_api.service.BannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BannerServiceImpl implements BannerService {
    private final BannerRepository bannerRepository;
    private final BannerConverter bannerConverter;

    @Override
    public List<BannerResponseDto> getBanner() {
        List<BannerEntity> bannerEntities = (List<BannerEntity>) bannerRepository.findAll();
        return bannerEntities.stream()
                .map(bannerConverter::entityToDto)
                .collect(Collectors.toList());
    }
}
