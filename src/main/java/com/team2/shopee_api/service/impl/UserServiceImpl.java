package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.UserConverter;
import com.team2.shopee_api.dto.request.CheckUserAccountRequestDto;
import com.team2.shopee_api.dto.request.UserLoginRequestDto;
import com.team2.shopee_api.dto.request.UserRegisterRequestDto;
import com.team2.shopee_api.dto.response.CheckUserAccountResponseDto;
import com.team2.shopee_api.dto.response.UserLoginResponseDto;
import com.team2.shopee_api.dto.response.UserResponseDto;
import com.team2.shopee_api.entity.UserEntity;
import com.team2.shopee_api.exception.ResourceNotFoundException;
import com.team2.shopee_api.repository.UserRepository;
import com.team2.shopee_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;


    private final UserConverter userConverter;


    public UserLoginResponseDto UserLogin(UserLoginRequestDto userLoginRequestDto) {
        UserEntity userEntity = userRepository.searchByKeyword(userLoginRequestDto.getKeyword()).get();
        UserLoginResponseDto userLoginResponseDto = new UserLoginResponseDto();
        if (userEntity.getPassword().equals(userLoginRequestDto.getPassword())) {
            String token = generateSimpleToken();
            userLoginResponseDto.setId(userEntity.getId());
            userLoginResponseDto.setToken(token);
            userLoginResponseDto.setKeyword(userLoginRequestDto.getKeyword());
            userLoginResponseDto.setMessage("Successfully logged in");
            userLoginResponseDto.setCartId(userEntity.getCart().getId());
            return userLoginResponseDto;

        }
        userLoginResponseDto.setKeyword("Can't access this user");
        userLoginResponseDto.setToken("Can't create token");
        userLoginResponseDto.setMessage("Invalid keyword or password");
        return userLoginResponseDto;
    }

    private String generateSimpleToken() {
        return UUID.randomUUID().toString();
    }

    public UserLoginResponseDto UserRegister(UserRegisterRequestDto userRegisterRequestDto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setPhone(userRegisterRequestDto.getPhone());
        userEntity.setPassword(userRegisterRequestDto.getPassword());
        Long userId = userRepository.save(userEntity).getId();
        String token = generateSimpleToken();
        UserLoginResponseDto userLoginResponseDto = new UserLoginResponseDto();
        userLoginResponseDto.setId(userId);
        userLoginResponseDto.setToken(token);
        userLoginResponseDto.setKeyword(userRegisterRequestDto.getPhone());
        userLoginResponseDto.setMessage("Successfully registered");
        userLoginResponseDto.setCartId(userEntity.getCart().getId());
        return userLoginResponseDto;

    }


    public CheckUserAccountResponseDto CheckUserAccount(CheckUserAccountRequestDto CheckUserAccount) {
        UserEntity userEntity = userRepository.searchByPhone(CheckUserAccount.getPhone());
        CheckUserAccountResponseDto checkUserAccountResponseDto = new CheckUserAccountResponseDto();
        if (userEntity != null && userEntity.getPhone().equals(CheckUserAccount.getPhone())) {
            checkUserAccountResponseDto.setMessage("User exists");
            return checkUserAccountResponseDto;

        }

        checkUserAccountResponseDto.setMessage("Refuse to register");
        return checkUserAccountResponseDto;

    }

    @Override
    public UserResponseDto getUserDetail(Long userId) {
        UserEntity userEntity = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return userConverter.convertUserEntityToInfoDto(userEntity);
    }

}
