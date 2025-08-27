package com.ksivlay.hotelmanagementapp.services;

public interface CallbackApiResponse<T> {
    void onSuccess(T response);
    void onError(String message);
    void onLoading();
    void onHidLoading();

}
