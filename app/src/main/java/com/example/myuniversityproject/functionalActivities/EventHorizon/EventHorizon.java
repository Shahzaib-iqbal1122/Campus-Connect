package com.example.myuniversityproject.functionalActivities.EventHorizon;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.List;

public class EventHorizon extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EventAdapter eventAdapter;
    private List<EventModelClass> eventList;
    private DatabaseHelper databaseHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_horizon);

        databaseHelper = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerViewEvents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        databaseHelper = new DatabaseHelper(this);
        eventList = databaseHelper.getAllEvents(); // Fetching events from SQLite

        eventAdapter = new EventAdapter(this, eventList);
        recyclerView.setAdapter(eventAdapter);



    }
}