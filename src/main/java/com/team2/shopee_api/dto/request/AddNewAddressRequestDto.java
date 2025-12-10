package com.team2.shopee_api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddNewAddressRequestDto {
    private String nameReceiver;
    private String phone;
    private String street;
    private String ward;
    private String district;
    private String province;

}
