package com.team2.shopee_api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginRequestDto {
    private String keyword;
    private String password;
}
