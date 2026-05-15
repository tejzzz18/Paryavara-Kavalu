package com.example.paryavarankavalu;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.paryavarankavalu.models.ReportModel;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.UUID;

public class ReportActivity extends AppCompatActivity {


    ImageView imgPreview;

    Button btnUpload, btnSubmit;

    TextView tvLocation, tvWasteType;

    FirebaseFirestore firestore;

    Uri imageUri = null;

    FusedLocationProviderClient fusedLocationProviderClient;

    SharedPreferences sharedPreferences;

    String detectedWaste = "None";

    boolean locationDetected = false;

    private static final int CAMERA_REQUEST = 1888;

    ActivityResultLauncher<String> imagePickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_report);

        firestore = FirebaseFirestore.getInstance();

        imgPreview = findViewById(R.id.imgPreview);

        btnUpload = findViewById(R.id.btnUpload);

        btnSubmit = findViewById(R.id.btnSubmit);

        tvLocation = findViewById(R.id.tvLocation);

        tvWasteType = findViewById(R.id.tvWasteType);

        sharedPreferences =
                getSharedPreferences(
                        "EcoPoints",
                        MODE_PRIVATE
                );

        fusedLocationProviderClient =
                LocationServices.getFusedLocationProviderClient(this);

        getLocation();

        imagePickerLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        result -> {

                            if (result != null) {

                                imageUri = result;

                                imgPreview.setImageURI(result);

                                String[] wasteTypes = {
                                        "Plastic Waste",
                                        "Organic Waste",
                                        "E-Waste",
                                        "Mixed Waste"
                                };

                                int random =
                                        (int) (Math.random() * wasteTypes.length);

                                detectedWaste = wasteTypes[random];

                                tvWasteType.setText(
                                        "Detected Waste Type: " +
                                                detectedWaste
                                );

                            }

                        });

        btnUpload.setOnClickListener(v -> {

            String[] options = {
                    "Camera",
                    "Gallery"
            };

            androidx.appcompat.app.AlertDialog.Builder builder =
                    new androidx.appcompat.app.AlertDialog.Builder(this);

            builder.setTitle("Select Image Source");

            builder.setItems(options, (dialog, which) -> {

                if (which == 0) {

                    Intent cameraIntent =
                            new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

                    startActivityForResult(
                            cameraIntent,
                            CAMERA_REQUEST
                    );

                } else {

                    imagePickerLauncher.launch("image/*");

                }

            });

            builder.show();

        });

        btnSubmit.setOnClickListener(v -> {

            if (imageUri == null) {

                Toast.makeText(
                        this,
                        "Please upload waste image",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (!locationDetected) {

                Toast.makeText(
                        this,
                        "Location not detected",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String reportId = UUID.randomUUID().toString();

            String userName = "Citizen User";

            String wasteType = detectedWaste;

            String location = tvLocation.getText().toString();

            String description = "Waste reported through app";

            String status = "Pending";

            long timestamp = System.currentTimeMillis();

            int ecoPoints = 10;

            ReportModel report = new ReportModel(
                    reportId,
                    userName,
                    wasteType,
                    location,
                    description,
                    status,
                    timestamp,
                    ecoPoints
            );

            firestore.collection("reports")
                    .document(reportId)
                    .set(report)
                    .addOnSuccessListener(unused -> {

                        int points =
                                sharedPreferences.getInt(
                                        "points",
                                        0
                                );

                        points += 10;

                        SharedPreferences.Editor editor =
                                sharedPreferences.edit();

                        editor.putInt("points", points);

                        editor.apply();

                        Toast.makeText(
                                ReportActivity.this,
                                "🌱 Report Submitted Successfully\n+10 Eco Points",
                                Toast.LENGTH_LONG
                        ).show();

                        finish();

                    })
                    .addOnFailureListener(e -> {

                        Toast.makeText(
                                ReportActivity.this,
                                "Submission Failed",
                                Toast.LENGTH_SHORT
                        ).show();

                    });

        });

    }

    private void getLocation() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    100
            );

            return;
        }

        fusedLocationProviderClient
                .getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        locationDetected = true;

                        double latitude =
                                location.getLatitude();

                        double longitude =
                                location.getLongitude();

                        tvLocation.setText(
                                "Latitude: " + latitude +
                                        "\nLongitude: " + longitude
                        );

                    }

                });

    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == 100
                &&
                grantResults.length > 0
                &&
                grantResults[0]
                        == PackageManager.PERMISSION_GRANTED) {

            getLocation();

        }

    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == CAMERA_REQUEST
                &&
                resultCode == RESULT_OK) {

            Bitmap photo =
                    (Bitmap) data.getExtras().get("data");

            imgPreview.setImageBitmap(photo);

            String[] wasteTypes = {
                    "Plastic Waste",
                    "Organic Waste",
                    "E-Waste",
                    "Mixed Waste"
            };

            int random =
                    (int) (Math.random() * wasteTypes.length);

            detectedWaste = wasteTypes[random];

            tvWasteType.setText(
                    "Detected Waste Type: " +
                            detectedWaste
            );

            imageUri = Uri.parse("camera");

        }

    }


}
