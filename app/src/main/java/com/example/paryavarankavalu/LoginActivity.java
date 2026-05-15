package com.example.paryavarankavalu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnStart = findViewById(R.id.btnStart);
        TextView marqueeText = findViewById(R.id.marqueeText);
        marqueeText.setSelected(true);
        marqueeText.setSingleLine(true);

        btnStart.setOnClickListener(v -> {

            Intent intent =
                    new Intent(LoginActivity.this,
                            MainActivity.class);

            startActivity(intent);
        });
    }
}