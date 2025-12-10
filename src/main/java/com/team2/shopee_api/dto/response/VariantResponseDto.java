package com.team2.shopee_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.util.Date;


@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VariantResponseDto {

    private long id;

    private String color;

    private String size;

    private String image;

    private Date created_at;

    private Date updated_at;

    private Integer quantity;
}
