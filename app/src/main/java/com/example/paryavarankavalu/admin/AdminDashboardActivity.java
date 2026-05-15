package com.example.paryavarankavalu.admin;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paryavarankavalu.R;
import com.example.paryavarankavalu.adapters.ReportAdapter;
import com.example.paryavarankavalu.models.ReportModel;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {

    RecyclerView recyclerReports;

    TextView tvTotalReports,
            tvPendingReports,
            tvResolvedReports,
            tvHotspots;

    FirebaseFirestore firestore;

    ArrayList<ReportModel> reportList;

    ReportAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_admin_dashboard);

        recyclerReports =
                findViewById(R.id.recyclerReports);

        tvTotalReports =
                findViewById(R.id.tvTotalReports);

        tvPendingReports =
                findViewById(R.id.tvPendingReports);

        tvResolvedReports =
                findViewById(R.id.tvResolvedReports);

        tvHotspots =
                findViewById(R.id.tvHotspots);

        recyclerReports.setLayoutManager(
                new LinearLayoutManager(this)
        );

        reportList = new ArrayList<>();

        adapter = new ReportAdapter(reportList);

        recyclerReports.setAdapter(adapter);

        firestore = FirebaseFirestore.getInstance();

        loadReports();

    }

    private void loadReports() {

        firestore.collection("reports")
                .addSnapshotListener(
                        new EventListener<QuerySnapshot>() {

                            @Override
                            public void onEvent(
                                    QuerySnapshot value,
                                    FirebaseFirestoreException error
                            ) {

                                reportList.clear();

                                int total = 0;

                                int pending = 0;

                                int resolved = 0;

                                if (value != null) {

                                    for (QueryDocumentSnapshot document
                                            : value) {

                                        ReportModel report =
                                                document.toObject(
                                                        ReportModel.class
                                                );

                                        reportList.add(report);

                                        total++;

                                        if (report.getStatus()
                                                .equals("Pending")) {

                                            pending++;

                                        }

                                        if (report.getStatus()
                                                .equals("Resolved")) {

                                            resolved++;

                                        }

                                    }

                                    adapter.notifyDataSetChanged();

                                    tvTotalReports.setText(
                                            String.valueOf(total)
                                    );

                                    tvPendingReports.setText(
                                            String.valueOf(pending)
                                    );

                                    tvResolvedReports.setText(
                                            String.valueOf(resolved)
                                    );

                                    tvHotspots.setText(
                                            String.valueOf(total / 2 + 1)
                                    );

                                }

                            }

                        });

    }
}