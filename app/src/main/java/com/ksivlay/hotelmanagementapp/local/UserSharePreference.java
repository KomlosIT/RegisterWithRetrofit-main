package com.ksivlay.hotelmanagementapp.local;

import android.content.Context;
import android.content.SharedPreferences;

import com.ksivlay.hotelmanagementapp.remote.models.response.LoginResponse;

public class UserSharePreference {
    public static void saveToken(LoginResponse data, Context context){
        SharedPreferences sharedPreferences = context.getSharedPreferences("USER_DB",context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("access_token", data.getAccessToken());
        editor.putString("refresh_token", data.getRefreshToken());
        editor.apply();
    }

    public static String getAccessToken(Context context){
        SharedPreferences sharedPreferences = context.getSharedPreferences("USER_DB",context.MODE_PRIVATE);
        return sharedPreferences.getString("access_token","");
    }

    public static String getRefreshToken(Context context){
        SharedPreferences sharedPreferences = context.getSharedPreferences("USER_DB",context.MODE_PRIVATE);
        return sharedPreferences.getString("refresh_token","");
    }
}
