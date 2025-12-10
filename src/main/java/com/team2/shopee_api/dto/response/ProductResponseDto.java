package com.team2.shopee_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductResponseDto implements Serializable {

    private Long id;

    private Date createdAt;

//    private String createdBy;

    private Date updatedAt;

//    private String updateBy;

    private String name;

    private Integer price;

    private Integer ratings;

    private Integer sold;

    private Double star;

    private String description;

    private String thumbnail;

    private String video;

    private Boolean isActive;

    private List<VariantResponseDto> variants;

    private CategoryResponseDto category;
}
