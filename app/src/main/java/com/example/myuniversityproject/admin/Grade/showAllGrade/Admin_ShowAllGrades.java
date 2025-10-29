package com.example.myuniversityproject.admin.Grade.showAllGrade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class Admin_ShowAllGrades extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private GradeAdapters adapter;

    private List<GradeModelClass> GradeList; // ✅ Global list
    private SearchView searchViewUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_show_all_grades);

        recyclerView = findViewById(R.id.recyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        dbHelper = new DatabaseHelper(this);
        GradeList = dbHelper.getAllGradeForAdmin();
        adapter = new GradeAdapters(this,GradeList);
        recyclerView.setAdapter(adapter);

        searchViewUserId.requestFocus();
        searchViewUserId.setOnClickListener(v -> searchViewUserId.setIconified(false));


        searchViewUserId.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterById(query);
                return true;
            }
            @Override
            public boolean onQueryTextChange(String newText) {
                filterById(newText);
                return true;
            }

            private void filterById(String text) {
                List<GradeModelClass> filteredList = new ArrayList<>();
                for (GradeModelClass item : GradeList) {
                    if (String.valueOf(item.getUserId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });



    }
}