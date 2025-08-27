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
import com.ksivlay.hotelmanagementapp.remote.models.request.RegisterRequest;
import com.ksivlay.hotelmanagementapp.remote.repository.AuthRepository;
import com.ksivlay.hotelmanagementapp.services.CallbackApiResponse;

public class RegisterActivity extends AppCompatActivity {

    private AuthRepository authRepository;
    private Button btnRegister;
    private ProgressBar progressbar;
    private EditText etFirstName, etLastName, etEmail, etPassword, etConfirmPassword, etPhone, etUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initView();

    }

    private void initView(){
        authRepository = new AuthRepository();
        btnRegister = findViewById(R.id.btnRegisterAcc);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etPhone = findViewById(R.id.etPhoneNumber);
        progressbar = findViewById(R.id.progressBar);
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onRegister();
            }
        });

    }

    private void onRegister(){
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if(firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()){
            Toast.makeText(this,"Please Enter all information",Toast.LENGTH_SHORT).show();
        }

        RegisterRequest request = new RegisterRequest();
        request.setFirstName(firstName);
        request.setLastName(lastName);
        request.setEmail(email);
        request.setPassword(password);
        request.setConfirmPassword(confirmPassword);
        request.setUsername(username);
        request.setPhoneNumber(phone);
        authRepository.register(request, new CallbackApiResponse<String>() {
            @Override
            public void onSuccess(String response) {
                showMessage(response);
                Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                startActivity(intent);
                finish();

            }

            @Override
            public void onError(String message) {
                showMessage(message);
            }

            @Override
            public void onLoading() {
                progressbar.setVisibility(View.VISIBLE);
            }

            @Override
            public void onHidLoading() {
                progressbar.setVisibility(View.GONE);
            }
        });
    }

    private void showMessage(String message){
        Toast.makeText(RegisterActivity.this,message,Toast.LENGTH_SHORT).show();
    }
}