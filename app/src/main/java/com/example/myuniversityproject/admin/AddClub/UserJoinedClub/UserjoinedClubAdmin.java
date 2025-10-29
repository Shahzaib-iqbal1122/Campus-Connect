package com.example.myuniversityproject.admin.AddClub.UserJoinedClub;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AddClub.ShowAllClub.AdminShowAllClubAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class UserjoinedClubAdmin extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private UserJoinAdapter adapter;

    private List<StudentJoinedClubModelClass> clublist; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_userjoined_club_admin);

        recyclerView = findViewById(R.id.recyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        clublist = dbHelper.getAllStudentJoinedClubDetailsForAdmin();
        adapter = new UserJoinAdapter(clublist,this);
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
                List<StudentJoinedClubModelClass> filteredList = new ArrayList<>();
                for (StudentJoinedClubModelClass item : clublist) {
                    if (String.valueOf(item.getClubId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });



    }
}