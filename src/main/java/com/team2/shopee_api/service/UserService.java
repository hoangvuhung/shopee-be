package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.request.CheckUserAccountRequestDto;
import com.team2.shopee_api.dto.request.UserLoginRequestDto;
import com.team2.shopee_api.dto.request.UserRegisterRequestDto;

import com.team2.shopee_api.dto.response.CheckUserAccountResponseDto;
import com.team2.shopee_api.dto.response.UserLoginResponseDto;
import com.team2.shopee_api.dto.response.UserResponseDto;

public interface UserService {
    UserLoginResponseDto UserLogin(UserLoginRequestDto userLoginRequestDto);

    UserLoginResponseDto UserRegister(UserRegisterRequestDto userRegisterRequestDto);

    CheckUserAccountResponseDto CheckUserAccount(CheckUserAccountRequestDto checkUserAccountRequestDto);

    UserResponseDto getUserDetail(Long userId);
}
