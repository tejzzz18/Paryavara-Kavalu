package com.example.paryavarankavalu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.paryavarankavalu.admin.AdminDashboardActivity;

public class AdminLoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;

    Button btnAdminLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        etEmail = findViewById(R.id.etEmail);

        etPassword = findViewById(R.id.etPassword);

        btnAdminLogin =
                findViewById(R.id.btnAdminLogin);

        btnAdminLogin.setOnClickListener(v -> {

            String email =
                    etEmail.getText().toString().trim();

            String password =
                    etPassword.getText().toString().trim();

            if (email.equals("admin@paryavaran.gov")
                    &&
                    password.equals("admin123")) {

                Toast.makeText(
                        this,
                        "Government Access Granted",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                AdminLoginActivity.this,
                                AdminDashboardActivity.class
                        )
                );

            } else {

                Toast.makeText(
                        this,
                        "Unauthorized Access",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

    }
}