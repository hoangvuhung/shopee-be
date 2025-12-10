package com.team2.shopee_api.dto.response;

public class ResponseFailure extends ResponseSuccess {
    public ResponseFailure(int status, String message) {
        super(status, message);
    }
}
