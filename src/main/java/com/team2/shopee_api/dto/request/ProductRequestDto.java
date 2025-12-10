package com.team2.shopee_api.dto.request;

import lombok.Getter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;


@Getter
public class ProductRequestDto {

    @NotBlank(message = "name property is required")
    public String name;

    @Min(value = 1, message = "price must be greater than zero")
    public int price;

    @Min(value = 1, message = "quantity must be greater than zero")
    public int sold;

    public String description;

    @Size(max = 2048, message = "video url must be less than 2048 characters")
    public String video;

    @NotBlank(message = "thumbnail property is required")
    @Size(max = 2048, message = "thumbnail url must be less than 2048 characters")
    public String thumbnail;
}
