package com.example.myuniversityproject.admin.addNotification.ShowAllNotification;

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
import com.example.myuniversityproject.admin.AddClub.UserJoinedClub.StudentJoinedClubModelClass;
import com.example.myuniversityproject.admin.AddClub.UserJoinedClub.UserJoinAdapter;
import com.example.myuniversityproject.admin.EmergencyContects.ContactAdapter;
import com.example.myuniversityproject.admin.EmergencyContects.EmergencyContactModel;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ShowAllNotificationForAdmin extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private AllNotificationAdapter adapter;

    private List<ShowAllNotificationModelClass> notificationList; // ✅ Global list
    private SearchView searchViewUserId;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_notification_for_admin);

        recyclerView = findViewById(R.id.recyclerView);
        searchViewUserId = findViewById(R.id.searchViewUserId);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        dbHelper = new DatabaseHelper(this);
        notificationList = dbHelper.getAllNotificationForAdmin();
        adapter = new AllNotificationAdapter(this,notificationList);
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
                List<ShowAllNotificationModelClass> filteredList = new ArrayList<>();
                for (ShowAllNotificationModelClass item : notificationList) {
                    if (String.valueOf(item.getNotifyId()).contains(text.trim())) {
                        filteredList.add(item);
                    }
                }
                adapter.filterList(filteredList);
            }
        });


    }
}