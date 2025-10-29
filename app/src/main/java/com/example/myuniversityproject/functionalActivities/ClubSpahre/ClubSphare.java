package com.example.myuniversityproject.functionalActivities.ClubSpahre;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.List;

public class ClubSphare extends AppCompatActivity implements ClubActivitiesAdapter.OnJoinClickListener {

    private RecyclerView recyclerView;
    private ClubActivitiesAdapter adapter;
    private DatabaseHelper dbHelper;

    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_club_sphare);

        userId = getIntent().getIntExtra("userId", -1);

        recyclerView = findViewById(R.id.recyclerViewClubs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);

        // ✅ **Database se data fetch karna**
        loadClubActivities();
    }

    private void loadClubActivities() {
        List<ClubActivityModelClass> clubList = dbHelper.getAllClubActivities();
        adapter = new ClubActivitiesAdapter(this, clubList, this);
        recyclerView.setAdapter(adapter);
    }

    // ✅ **Join Button Click Handle Karna**
    @Override
    public void onJoinClick(int clubId) {
        long result = dbHelper.insertUserActivity(userId, clubId);
        if (result != -1) {
            Toast.makeText(this, "Joined Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Already Joined!", Toast.LENGTH_SHORT).show();
        }


    }
}