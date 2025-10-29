package com.example.myuniversityproject.admin.AllProfessor.ListOfProfessor;

import android.annotation.SuppressLint;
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
import com.example.myuniversityproject.admin.Grade.showAllGrade.GradeAdapters;
import com.example.myuniversityproject.admin.Grade.showAllGrade.GradeModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class AdminListOfProfessor extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private ProfessorAdapter adapter;

    private List<ProfessorModelClass> ProfessorList; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_list_of_professor);

        recyclerView = findViewById(R.id.recyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        dbHelper = new DatabaseHelper(this);
        ProfessorList = dbHelper.getAllProfessorForAdmin();
        adapter = new ProfessorAdapter(this, ProfessorList);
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
                List<ProfessorModelClass> filteredList = new ArrayList<>();
                for (ProfessorModelClass item : ProfessorList) {
                    if (String.valueOf(item.getId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });


    }
}