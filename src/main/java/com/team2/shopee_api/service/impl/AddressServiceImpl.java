package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.AddressConverter;
import com.team2.shopee_api.dto.request.AddNewAddressRequestDto;
import com.team2.shopee_api.dto.response.UserAddressResponseDto;
import com.team2.shopee_api.entity.AddressEntity;
import com.team2.shopee_api.entity.UserEntity;
import com.team2.shopee_api.exception.ResourceNotFoundException;
import com.team2.shopee_api.repository.AddressRepository;
import com.team2.shopee_api.repository.UserRepository;
import com.team2.shopee_api.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AddressConverter addressConverter;

    public UserAddressResponseDto createNewAddress(Long userId, AddNewAddressRequestDto addNewAddressRequestDto) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        AddressEntity addressEntity = addressConverter.dtoToEntity(addNewAddressRequestDto);
        addressEntity.setUser(userEntity);
        addressRepository.save(addressEntity);

        return addressConverter.entityToDto(addressEntity);
    }


    public List<UserAddressResponseDto> getUserAddresses(Long userId) {
        List<AddressEntity> addressEntities = addressRepository.findByUserId(userId);
        return addressConverter.entitiesToListDto(addressEntities);
    }

    public void deleteAddress(Long addressId) {
        AddressEntity addressEntity = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));
        addressEntity.setDeleted(true);
        addressRepository.save(addressEntity);
    }

    public UserAddressResponseDto updateAddress(Long addressId,
                                                AddNewAddressRequestDto addNewAddressRequestDto) {
        AddressEntity addressEntity = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));
        addressEntity.setStreet(addNewAddressRequestDto.getStreet());
        addressEntity.setWard(addNewAddressRequestDto.getWard());
        addressEntity.setDistrict(addNewAddressRequestDto.getDistrict());
        addressEntity.setProvince(addNewAddressRequestDto.getProvince());
        addressEntity.setPhone(addNewAddressRequestDto.getPhone());
        addressEntity.setNameReceiver(addNewAddressRequestDto.getNameReceiver());

        addressRepository.save(addressEntity);

        return addressConverter.entityToDto(addressEntity);
    }
}
