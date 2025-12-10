package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.response.BannerResponseDto;
import com.team2.shopee_api.service.BannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/banner")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000/")
public class BannerController {
    private final BannerService bannerService;

    @GetMapping("/")
    ResponseEntity<List<BannerResponseDto>> getBanner() {
        List<BannerResponseDto> getBanner = bannerService.getBanner();
        return ResponseEntity.ok(getBanner);
    }
}
