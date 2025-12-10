package com.team2.shopee_api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterRequestDto {
    private String phone;
    private String password;
}
