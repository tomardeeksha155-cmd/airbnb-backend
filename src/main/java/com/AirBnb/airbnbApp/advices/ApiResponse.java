package com.AirBnb.airbnbApp.advices;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T>{
    private LocalDateTime timeStamp;
    private T body;
    private ApiError apiError;

    public ApiResponse()
    {
        this.timeStamp = LocalDateTime.now();
    }

    public ApiResponse(T body)
    {
        this();
        this.body = body;
    }

    public ApiResponse(ApiError apiError)
    {
        this();
        this.apiError = apiError;
    }
}
