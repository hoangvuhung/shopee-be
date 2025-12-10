package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.response.BannerResponseDto;

import java.util.List;

public interface BannerService {
    List<BannerResponseDto> getBanner();
}
