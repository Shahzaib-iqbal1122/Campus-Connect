package com.example.myuniversityproject.admin.Discussion;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.Collections;
import java.util.List;

public class AdminDiscussion extends AppCompatActivity {
    RecyclerView recyclerView;
    AdminDiscussionAdapter adapter;
    List<DiscussionModel> discussionList;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_discussion);

        recyclerView = findViewById(R.id.admin_discussion_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);

        List<DiscussionModel> adminList = dbHelper.getAllDiscussionsforAdmin();
        Collections.reverse(adminList);

        adapter = new AdminDiscussionAdapter(this, adminList, dbHelper);
        recyclerView.setAdapter(adapter);

    }
}