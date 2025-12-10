package com.team2.shopee_api.service;

import com.team2.shopee_api.dto.request.AddNewAddressRequestDto;
import com.team2.shopee_api.dto.response.UserAddressResponseDto;

import java.util.List;

public interface AddressService {
    UserAddressResponseDto createNewAddress(Long id, AddNewAddressRequestDto addNewAddressRequestDto);
    List<UserAddressResponseDto> getUserAddresses(Long userId);
    void deleteAddress(Long addressId);
    UserAddressResponseDto updateAddress(Long addressId,
                                         AddNewAddressRequestDto addNewAddressRequestDto);
}
