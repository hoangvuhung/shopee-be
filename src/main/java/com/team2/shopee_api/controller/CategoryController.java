package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.response.CategoryResponseDto;
import com.team2.shopee_api.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000/")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/")
    ResponseEntity<List<CategoryResponseDto>> findAllCategories() {
        List<CategoryResponseDto> categoryList = categoryService.findAllCategories();
        return ResponseEntity.ok(categoryList);
    }
}
