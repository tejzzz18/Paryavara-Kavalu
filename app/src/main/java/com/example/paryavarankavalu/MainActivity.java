package com.example.paryavarankavalu;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {


    Button btnReportWaste,
            btnMap,
            btnLeaderboard,
            btnMyReports;

    TextView tvEcoPoints;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnReportWaste =
                findViewById(R.id.btnReportWaste);

        btnMap =
                findViewById(R.id.btnMap);

        btnLeaderboard =
                findViewById(R.id.btnLeaderboard);

        btnMyReports =
                findViewById(R.id.btnMyReports);

        tvEcoPoints =
                findViewById(R.id.tvEcoPoints);

        sharedPreferences =
                getSharedPreferences(
                        "EcoPoints",
                        MODE_PRIVATE
                );

        int points =
                sharedPreferences.getInt(
                        "points",
                        0
                );

        tvEcoPoints.setText(
                String.valueOf(points)
        );

        // REPORT BUTTON

        btnReportWaste.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            ReportActivity.class
                    )
            );

        });

        // MAP BUTTON

        btnMap.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            MapActivity.class
                    )
            );

        });

        // LEADERBOARD BUTTON

        btnLeaderboard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            LeaderboardActivity.class
                    )
            );

        });

        // MY REPORTS BUTTON

        btnMyReports.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            MyReportsActivity.class
                    )
            );

        });

        // BOTTOM NAVIGATION

        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        bottomNavigation.setSelectedItemId(R.id.nav_home);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {

                return true;

            }

            else if (item.getItemId() == R.id.nav_report) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                ReportActivity.class
                        )
                );

                return true;
            }

            else if (item.getItemId()
                    == R.id.nav_my_reports) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                MyReportsActivity.class
                        )
                );

                return true;
            }

            else if (item.getItemId()
                    == R.id.nav_leaderboard) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                LeaderboardActivity.class
                        )
                );

                return true;
            }

            return false;

        });

    }


}
