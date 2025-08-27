package com.ksivlay.hotelmanagementapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ksivlay.hotelmanagementapp.R;
import com.ksivlay.hotelmanagementapp.local.UserSharePreference;
import com.ksivlay.hotelmanagementapp.remote.models.request.LoginReqest;
import com.ksivlay.hotelmanagementapp.remote.models.response.LoginResponse;
import com.ksivlay.hotelmanagementapp.remote.repository.AuthRepository;
import com.ksivlay.hotelmanagementapp.remote.repository.LoginCallback;

public class LoginActivity extends AppCompatActivity {

    private EditText editUsername , editPassword;
    private Button btnLogin;
    private ProgressBar progressBar;

    private AuthRepository authRepository;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editUsername = findViewById(R.id.etUsername);
        editPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);
        authRepository = new AuthRepository();
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Login();
            }
        });
    }

    private void Login(){
        String username = editUsername.getText().toString();
        String password = editPassword.getText().toString();
        if(username.isEmpty() || password.isEmpty()){
            showMss("Please enter your username and password.");
        }
        progressBar.setVisibility(View.VISIBLE);
        LoginReqest loginReqest = new LoginReqest();
        loginReqest.setPassword(password);
        loginReqest.setPhoneNumber(username);
        authRepository.login(loginReqest, new LoginCallback() {
            @Override
            public void onSuccess(LoginResponse res) {
                if(res.getAccessToken() !=  null){
                    showMss("Login Successfully.");
                    progressBar.setVisibility(View.GONE);
                    UserSharePreference.saveToken(res,LoginActivity.this);
                    Intent intent = new Intent(LoginActivity.this,MainActivity.class);
                    startActivity(intent);
                    finish();
                }
            }

            @Override
            public void onError(String message) {
                showMss("Login Failed "+ message);
                progressBar.setVisibility(View.GONE);
            }
        });
    }
    private void showMss(String message){
        Toast.makeText(this,message,Toast.LENGTH_SHORT).show();
    }
}