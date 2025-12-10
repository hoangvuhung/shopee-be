package com.team2.shopee_api.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginResponseDto {
    private Long id;
    private String token;
    private String keyword;
    private String message;
    private  Long cartId;
}
