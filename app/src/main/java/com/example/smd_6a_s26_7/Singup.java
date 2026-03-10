package com.example.smd_6a_s26_7;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Singup extends AppCompatActivity {

    EditText etUsername, etPassword, etConfirmPassword;
    TextView tvLogin;
    Button btnCancel, btnSignup;
    SharedPreferences sPref;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_singup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

        tvLogin.setOnClickListener((v)->{
            startActivity(new Intent(Singup.this, Login.class));
            finish();
        });

        btnCancel.setOnClickListener((v)->{
            finish();
        });

        btnSignup.setOnClickListener((v)->{

            String username = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String cpass = etConfirmPassword.getText().toString().trim();

            if(pass.equals(cpass))
            {
                editor.putString("key_username", username);
                editor.putString("key_password", pass);
                editor.putBoolean("isLogin", true);
                editor.commit();
                Toast.makeText(this, "Registered", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Singup.this, MainActivity.class));
                finish();

                return;
            }

            Toast.makeText(this, "Password mis-match", Toast.LENGTH_SHORT).show();

        });

    }

    private void init()
    {
        btnCancel = findViewById(R.id.btnCancel);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etUsername = findViewById(R.id.etUsername);
        sPref = getSharedPreferences("user", MODE_PRIVATE);
        editor = sPref.edit();
    }
}