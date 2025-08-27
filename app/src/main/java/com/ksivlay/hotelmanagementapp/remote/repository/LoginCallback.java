package com.ksivlay.hotelmanagementapp.remote.repository;

import com.ksivlay.hotelmanagementapp.remote.models.response.LoginResponse;

public interface LoginCallback {
    void onSuccess(LoginResponse res);
    void onError (String message);
}
