package com.team2.shopee_api.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PageResponseDto <T>{
    private int totalPageCount;

    private long totalItemCount;

    private long currentPageItemCount;

    private long pageSize;

    private long currentPageIndex;

    private List<T> content = new ArrayList<>();

}
