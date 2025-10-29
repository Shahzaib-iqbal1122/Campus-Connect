package com.example.myuniversityproject.admin.AddClub.ShowAllClub;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;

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
import com.example.myuniversityproject.functionalActivities.ClubSpahre.ClubActivityModelClass;

import java.util.ArrayList;
import java.util.List;

public class Admin_Show_All_Club extends AppCompatActivity {

    private RecyclerView clubRecyclerView;
    private DatabaseHelper dbHelper;
    private AdminShowAllClubAdapter adapter;

    private List<ShowAllClubModelClass> clubList; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_show_all_club);

        clubRecyclerView = findViewById(R.id.clubRecyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        clubRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        clubList = dbHelper.getAllClubDetailsForAdmin();
        adapter = new AdminShowAllClubAdapter(this,clubList);
        clubRecyclerView.setAdapter(adapter);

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
                List<ShowAllClubModelClass> filteredList = new ArrayList<>();
                for (ShowAllClubModelClass item : clubList) {
                    if (String.valueOf(item.getClubId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });




    }

}