package com.example.paryavarankavalu;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paryavarankavalu.adapters.NoticeAdapter;
import com.example.paryavarankavalu.models.NoticeModel;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class NoticeActivity extends AppCompatActivity {

    RecyclerView recyclerNotices;

    ArrayList<NoticeModel> noticeList;

    NoticeAdapter adapter;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_notice);

        recyclerNotices =
                findViewById(R.id.recyclerNotices);

        recyclerNotices.setLayoutManager(
                new LinearLayoutManager(this)
        );

        noticeList = new ArrayList<>();

        adapter = new NoticeAdapter(noticeList);

        recyclerNotices.setAdapter(adapter);

        firestore = FirebaseFirestore.getInstance();

        loadNotices();

    }

    private void loadNotices() {

        firestore.collection("notices")
                .addSnapshotListener(
                        new EventListener<QuerySnapshot>() {

                            @Override
                            public void onEvent(
                                    QuerySnapshot value,
                                    FirebaseFirestoreException error
                            ) {

                                noticeList.clear();

                                if (value != null) {

                                    for (QueryDocumentSnapshot document
                                            : value) {

                                        NoticeModel notice =
                                                document.toObject(
                                                        NoticeModel.class
                                                );

                                        noticeList.add(notice);

                                    }

                                    adapter.notifyDataSetChanged();

                                }

                            }

                        });

    }
}