package com.team2.shopee_api.converter;

import com.team2.shopee_api.dto.request.AddNewAddressRequestDto;
import com.team2.shopee_api.dto.response.UserAddressResponseDto;
import com.team2.shopee_api.entity.AddressEntity;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressConverter {

    public UserAddressResponseDto entityToDto(AddressEntity addressEntity) {
        return UserAddressResponseDto.builder()
                .id(addressEntity.getId())
                .street(addressEntity.getStreet())
                .district(addressEntity.getDistrict())
                .ward(addressEntity.getWard())
                .province(addressEntity.getProvince())
                .country(addressEntity.getCountry())
                .userPhone(addressEntity.getPhone())
                .nameReceiver(addressEntity.getNameReceiver())
                .addressIsDeleted(addressEntity.isDeleted())
                .build();
    }

    public List<UserAddressResponseDto> entitiesToListDto(List<AddressEntity> addressEntities) {
        List<UserAddressResponseDto> result = new ArrayList<>();
        addressEntities.forEach(entity -> result.add(this.entityToDto(entity)));
        return result;
    }

    public AddressEntity dtoToEntity(AddNewAddressRequestDto addNewAddressRequestDto) {
        return AddressEntity.builder()
                .phone(addNewAddressRequestDto.getPhone())
                .street(addNewAddressRequestDto.getStreet())
                .ward(addNewAddressRequestDto.getWard())
                .district(addNewAddressRequestDto.getDistrict())
                .province(addNewAddressRequestDto.getProvince())
                .country("Việt Nam")  // Fixed value
                .nameReceiver(addNewAddressRequestDto.getNameReceiver())
                .build();
    }

}
