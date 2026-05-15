package com.example.paryavarankavalu;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paryavarankavalu.adapters.CitizenReportAdapter;
import com.example.paryavarankavalu.models.ReportModel;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class MyReportsActivity extends AppCompatActivity {

    RecyclerView recyclerMyReports;

    ArrayList<ReportModel> reportList;

    CitizenReportAdapter adapter;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_my_reports);

        recyclerMyReports =
                findViewById(R.id.recyclerMyReports);

        recyclerMyReports.setLayoutManager(
                new LinearLayoutManager(this)
        );

        reportList = new ArrayList<>();

        adapter =
                new CitizenReportAdapter(reportList);

        recyclerMyReports.setAdapter(adapter);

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

                                if (value != null) {

                                    for (QueryDocumentSnapshot document
                                            : value) {

                                        ReportModel report =
                                                document.toObject(
                                                        ReportModel.class
                                                );

                                        reportList.add(report);

                                    }

                                    adapter.notifyDataSetChanged();

                                }

                            }

                        });

    }
}