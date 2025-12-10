package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.request.AddNewAddressRequestDto;
import com.team2.shopee_api.dto.response.ResponseSuccess;
import com.team2.shopee_api.dto.response.UserAddressResponseDto;
import com.team2.shopee_api.dto.response.UserResponseDto;
import com.team2.shopee_api.service.AddressService;
import com.team2.shopee_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;


    private final UserService userService;

    @PostMapping("/{user-id}/address/new-address")
    public ResponseSuccess<UserAddressResponseDto> createAddress(@PathVariable("user-id") Long userId,
                                         @RequestBody AddNewAddressRequestDto requestDto) {
        UserAddressResponseDto responseDto = addressService.createNewAddress(userId, requestDto);
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Created address successfully", responseDto);
    }

    @GetMapping("/{user-id}/address/get-addresses")
    public ResponseSuccess<List<UserAddressResponseDto> > getAddresses(@PathVariable("user-id") Long userId) {

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Get addresses successfully", addressService.getUserAddresses(userId));
    }

    @PutMapping("/address/{address-id}/delete")
    public ResponseSuccess deleteAddress(@PathVariable("address-id") Long addressId) {
        addressService.deleteAddress(addressId);
        return new ResponseSuccess(HttpStatus.OK.value(), "Deleted address successfully");
    }

    @PutMapping("/address/{address-id}/update")
    public ResponseSuccess updateAddress(@PathVariable("address-id") Long addressId,
                                         @RequestBody AddNewAddressRequestDto requestDto) {
        addressService.updateAddress(addressId, requestDto);
        return new ResponseSuccess(HttpStatus.OK.value(), "Updated address successfully");
    }
}
