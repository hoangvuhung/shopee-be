package com.team2.shopee_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponseDto {
    private Long id;

    private String userName;

    private String token;

    private String message;

    private String phoneNumber;

    private List<UserAddressResponseDto> addresses = new ArrayList<>();

}
