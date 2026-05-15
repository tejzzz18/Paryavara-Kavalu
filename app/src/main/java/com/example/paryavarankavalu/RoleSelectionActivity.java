package com.example.paryavarankavalu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    Button btnCitizen, btnAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnCitizen = findViewById(R.id.btnCitizen);
        btnAdmin = findViewById(R.id.btnAdmin);

        btnCitizen.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            RoleSelectionActivity.this,
                            MainActivity.class
                    )
            );

        });

        btnAdmin.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            RoleSelectionActivity.this,
                            AdminLoginActivity.class
                    )
            );

        });
    }
}