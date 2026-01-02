package com.cricinfo.model.response;

public class ErrorResponse extends BaseResponse {

    public ErrorResponse(int status, String message) {
        super(status, message);
    }
}
