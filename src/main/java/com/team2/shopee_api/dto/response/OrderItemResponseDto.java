package com.team2.shopee_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponseDto {

    private long id;
    private String productName;
    private String productOwner;
    private int productPrice;
    private String productThumbnail;
    private String variantName;
    private int quantity;  // Thay đổi từ String sang int
    private int subtotalPrice;// Sửa đổi từ String sang int nếu cần thiết
}
