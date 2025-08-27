package com.ksivlay.hotelmanagementapp.services;

import com.ksivlay.hotelmanagementapp.remote.models.request.LoginReqest;
import com.ksivlay.hotelmanagementapp.remote.models.request.RegisterRequest;
import com.ksivlay.hotelmanagementapp.remote.models.response.BaseResponse;
import com.ksivlay.hotelmanagementapp.remote.models.response.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/api/oauth/token")
    Call<LoginResponse> login(@Body LoginReqest reqest);
    @POST("/api/oauth/register")
    Call<BaseResponse<String>> register(@Body RegisterRequest request);
}
