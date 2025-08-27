package com.ksivlay.hotelmanagementapp.remote.repository;

import com.ksivlay.hotelmanagementapp.remote.models.request.LoginReqest;
import com.ksivlay.hotelmanagementapp.remote.models.request.RegisterRequest;
import com.ksivlay.hotelmanagementapp.remote.models.response.BaseResponse;
import com.ksivlay.hotelmanagementapp.remote.models.response.LoginResponse;
import com.ksivlay.hotelmanagementapp.services.ApiClient;
import com.ksivlay.hotelmanagementapp.services.ApiService;
import com.ksivlay.hotelmanagementapp.services.CallbackApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {
    private ApiService apiService;
    public AuthRepository(){
        apiService = ApiClient.getClient().create(ApiService.class);
    }
    public void login(LoginReqest request, LoginCallback loginCallback){
        //final LoginResponse loginResponse = new LoginResponse();

        apiService.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    loginCallback.onSuccess(response.body());
                }else {
                    loginCallback.onError("You username or password incorrect.");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                loginCallback.onError(t.getMessage());
            }
        });
    }

    public void register(RegisterRequest req, CallbackApiResponse<String> registerCallback){
        try{
            req.setProfile("None");
            req.setRole("USER");
            registerCallback.onLoading();
            apiService.register(req).enqueue(new Callback<BaseResponse<String>>() {
                @Override
                public void onResponse(Call<BaseResponse<String>> call, Response<BaseResponse<String>> response) {
                    registerCallback.onHidLoading();
                    if(response.isSuccessful() && response.body() != null){
                        registerCallback.onSuccess("Register Successfully");
                    }else{
                        registerCallback.onError(response.body().getMessage());
                    }
                }

                @Override
                public void onFailure(Call<BaseResponse<String>> call, Throwable t) {
                    registerCallback.onHidLoading();
                    registerCallback.onError(t.getMessage());
                }
            });
        }catch (Throwable e){
            registerCallback.onHidLoading();
            registerCallback.onError(e.getMessage());
        }


    }
}
