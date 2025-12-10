package com.team2.shopee_api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserAddressResponseDto {
    private Long id;
    private String nameReceiver;
    private String street;
    private String ward;
    private String district;
    private String province;
    private String country;
    private Boolean addressIsDeleted;
    private String userPhone;
}
