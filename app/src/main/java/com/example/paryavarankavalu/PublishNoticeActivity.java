package com.example.paryavarankavalu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.paryavarankavalu.models.NoticeModel;
import com.google.firebase.firestore.FirebaseFirestore;

public class PublishNoticeActivity extends AppCompatActivity {

    EditText etTitle, etDescription;

    Button btnPublish;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_publish_notice);

        etTitle = findViewById(R.id.etTitle);

        etDescription =
                findViewById(R.id.etDescription);

        btnPublish =
                findViewById(R.id.btnPublish);

        firestore = FirebaseFirestore.getInstance();

        btnPublish.setOnClickListener(v -> {

            String title =
                    etTitle.getText().toString().trim();

            String description =
                    etDescription.getText().toString().trim();

            if (title.isEmpty()
                    || description.isEmpty()) {

                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            NoticeModel notice =
                    new NoticeModel(
                            title,
                            description,
                            System.currentTimeMillis()
                    );

            firestore.collection("notices")
                    .add(notice)
                    .addOnSuccessListener(documentReference -> {

                        Toast.makeText(
                                this,
                                "Notice Published",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    });

        });

    }
}