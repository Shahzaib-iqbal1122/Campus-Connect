package com.example.myuniversityproject.bottomBarButtom.notification;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;
import com.example.myuniversityproject.functionalActivities.EventHorizon.EventAdapter;
import com.example.myuniversityproject.functionalActivities.EventHorizon.EventModelClass;

import java.util.List;

public class Notification extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NotificationAdapter notificationAdapter;
    private List<NotificationModelClass> notificationList;
    private DatabaseHelper databaseHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notification);

        databaseHelper = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerViewNotification);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        notificationList = databaseHelper.getAllNotification();
        notificationAdapter = new NotificationAdapter(this,notificationList);
        recyclerView.setAdapter(notificationAdapter);






    }
}