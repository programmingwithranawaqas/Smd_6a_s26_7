package com.example.smd_6a_s26_7;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.Signature;

public class Login extends AppCompatActivity {

    EditText etUsername, etPassword;
    TextView tvSignup;
    Button btnCancel, btnLogin;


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
        init();
        tvSignup.setOnClickListener((v)->{
            startActivity(new Intent(Login.this, Singup.class));
            finish();
        });

        btnCancel.setOnClickListener((v)->{
            finish();
        });

        btnLogin.setOnClickListener((v)->{
            String username = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString();
            SharedPreferences sPref = getSharedPreferences("user", MODE_PRIVATE);
            SharedPreferences.Editor editor = sPref.edit();
            if(!username.isEmpty() && username.equals(sPref.getString("key_username", ""))
            && !pass.isEmpty() && pass.equals(sPref.getString("key_password", "")))
            {
                editor.putBoolean("isLogin", true);
                editor.commit();

                startActivity(new Intent(Login.this, MainActivity.class));
                finish();
                return;
            }

            Toast.makeText(this, "Something is invalid", Toast.LENGTH_SHORT).show();

        });


    }

    private void init()
    {
        btnCancel = findViewById(R.id.btnCancel);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);
        etPassword = findViewById(R.id.etPassword);
        etUsername = findViewById(R.id.etUsername);
    }
}