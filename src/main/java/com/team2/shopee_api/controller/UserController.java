package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.request.CheckUserAccountRequestDto;
import com.team2.shopee_api.dto.request.UserLoginRequestDto;
import com.team2.shopee_api.dto.request.UserRegisterRequestDto;
import com.team2.shopee_api.dto.response.CheckUserAccountResponseDto;
import com.team2.shopee_api.dto.response.ResponseSuccess;
import com.team2.shopee_api.dto.response.UserLoginResponseDto;
import com.team2.shopee_api.dto.response.UserResponseDto;
import com.team2.shopee_api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseSuccess<UserLoginResponseDto> login(@RequestBody UserLoginRequestDto userLoginRequestDto) {
        UserLoginResponseDto userLoginResponseDto = userService.UserLogin(userLoginRequestDto);
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Successfully connected keyword and password with database ", userLoginResponseDto);
    }

    @PostMapping("/register")
    public ResponseSuccess<UserLoginResponseDto> createUser(@RequestBody UserRegisterRequestDto userRegisterRequestDto) {
        UserLoginResponseDto userLoginResponseDto = userService.UserRegister(userRegisterRequestDto);
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Register Successful", userLoginResponseDto);
    }


    @PostMapping("/check-account")
    public ResponseSuccess<CheckUserAccountResponseDto> checkAccount(@RequestBody CheckUserAccountRequestDto checkUserAccountRequestDto) {
        CheckUserAccountResponseDto checkUserAccountResponseDto = userService.CheckUserAccount(checkUserAccountRequestDto);

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Successfully checked phone number with database", checkUserAccountResponseDto);
    }

    @GetMapping("/{user-id}/info")

    public ResponseSuccess<UserResponseDto> getUserInfo(@PathVariable("user-id") Long userId) {

        return new ResponseSuccess<>(HttpStatus.OK.value(), "get user info Successfully", userService.getUserDetail(userId));
    }


}
