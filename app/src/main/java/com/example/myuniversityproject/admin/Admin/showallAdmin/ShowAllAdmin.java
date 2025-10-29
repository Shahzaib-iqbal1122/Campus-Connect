package com.example.myuniversityproject.admin.Admin.showallAdmin;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ShowAllAdmin extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;

    private AdminAdapter adapter;

    private List<AdminModelClass> adminList; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_admin);

        recyclerView = findViewById(R.id.recyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        adminList = dbHelper.ShowAllAdminsToAdmin();
        adapter = new AdminAdapter(this,adminList);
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
                List<AdminModelClass> filteredList = new ArrayList<>();
                for (AdminModelClass item : adminList) {
                    if (String.valueOf(item.getId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });



    }
}