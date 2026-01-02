package com.cricinfo.model.response;

public class SuccessResponse<T> extends BaseResponse {
    private T data;

    public SuccessResponse(int status, String message, T data) {
        super(status, message);
        this.data = data;
    }
}
