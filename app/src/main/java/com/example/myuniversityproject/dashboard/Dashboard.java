package com.example.myuniversityproject.dashboard;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.bottomBarButtom.BottomProfile.BottomProfileAccount;
import com.example.myuniversityproject.bottomBarButtom.Discussion.Discussion;
import com.example.myuniversityproject.bottomBarButtom.notification.Notification;
import com.example.myuniversityproject.database.DatabaseHelper;
import com.example.myuniversityproject.functionalActivities.CampusMap;
import com.example.myuniversityproject.functionalActivities.ClubSpahre.ClubSphare;
import com.example.myuniversityproject.functionalActivities.Emergency.Emergency;
import com.example.myuniversityproject.functionalActivities.EventHorizon.EventHorizon;
import com.example.myuniversityproject.functionalActivities.StudentHub;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class Dashboard extends AppCompatActivity {

    @SuppressLint("MissingSuperCall")
    private RecyclerView recyclerView;
    private CardAdapter adapter;
    private LinearLayout topBar;
    private BottomBar bottomBar;

    //bottom bar
    private  ImageView profile_icon , home_icon, notification_icon, message_icon;
    private CircleImageView profileImage;

    private TextView userRole , userName;
    private int userId;

    DatabaseHelper dbhelper;


    private interface CourseRepository {
        List<CardItem> getCourseList();
    }

    private class MackCourseRepository implements CourseRepository {
        @Override
        public List<CardItem> getCourseList() {
            ArrayList<CardItem> cardItems = new ArrayList<>();
            cardItems.add(new CardItem(R.drawable.ic_student, "Student Hub"));
            cardItems.add(new CardItem(R.drawable.ic_campus, "Campus Map & \n Navigation"));
            cardItems.add(new CardItem(R.drawable.ic_event_calender, "Event Horizon"));
            cardItems.add(new CardItem(R.drawable.ic_club_sphare, "Club Sphere"));
            cardItems.add(new CardItem(R.drawable.ic_emergency, "Emergency"));
            return cardItems;
        }
    }

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        dbhelper = new DatabaseHelper(this);


        // Initialize UI elements
        topBar = findViewById(R.id.topBar);
        bottomBar = findViewById(R.id.bottomBar);
        recyclerView = findViewById(R.id.recyclerView);
        profile_icon = findViewById(R.id.profile_icon);
        home_icon = findViewById(R.id.home_icon);
        message_icon =  findViewById(R.id.message_icon);
        notification_icon = findViewById(R.id.notification_icon);
        userRole = findViewById(R.id.userRole);
        userName = findViewById(R.id.userName);
        profileImage = findViewById(R.id.profileImage);

        userId = getIntent().getIntExtra("userId", -1);
        userRole.setText("Student-ID: " + userId);



        profile_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(Dashboard.this, BottomProfileAccount.class);
                String userName = getIntent().getStringExtra("userName"); // Get the ORIGINAL username
                i.putExtra("userId", userId);

                if (userName != null) {
                    i.putExtra("userName", userName); // Pass the ORIGINAL username
                }
                startActivity(i);
            }
        });

        home_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Dashboard.this,Dashboard.class);
                String userName = getIntent().getStringExtra("userName"); // Get the ORIGINAL username
                i.putExtra("userId", userId);

                if (userName != null) {
                    i.putExtra("userName", userName); // Pass the ORIGINAL username
                }
                startActivity(i);
            }
        });

        notification_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Dashboard.this, Notification.class);
                startActivity(i);
            }
        });

        message_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Dashboard.this, Discussion.class);
                i.putExtra("userId", userId);
                Log.d("DiscussionActivity", "Received userId: " + userId);
                startActivity(i);
            }
        });



        String userName = getIntent().getStringExtra("userName");



        if (userName != null) {
            this.userName.setText(userName);  // ✅ Correct: Show actual username
        } else {
            this.userName.setText("Guest");
        }
        profileImage.setImageResource(R.drawable.ic_profile_placeholder); // Default profile image



        // Set up the RecyclerView
        CourseRepository courseRepository = new MackCourseRepository();
        adapter = new CardAdapter(this, courseRepository.getCourseList());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter); // Connect the adapter to the RecyclerView


        adapter.setOnItemClickListener(position -> {
            switch(position){
                case 0:
                    Intent studentHub = new Intent(Dashboard.this, StudentHub.class);
                    String userDegree = getIntent().getStringExtra("userDegree");
                    studentHub.putExtra("userDegree", userDegree);
                    studentHub.putExtra("userId",userId);
                    String userName1 = getIntent().getStringExtra("userName");
                    if (userName1 != null) {
                        studentHub.putExtra("userName", userName1);
                    }

                    startActivity(studentHub);
                    break;
                case 1:
                    Intent campusMap = new Intent(Dashboard.this, CampusMap.class);
                    startActivity(campusMap);
                    break;
                case 2:
                    Intent Event = new Intent(Dashboard.this, EventHorizon.class);
                    startActivity(Event);
                    break;
                case 3:
                    Intent Club = new Intent(Dashboard.this, ClubSphare.class);
                    Club.putExtra("userId", userId);
                    startActivity(Club);
                    break;
                case 4:
                    Intent Emer = new Intent(Dashboard.this, Emergency.class);
                    startActivity(Emer);
                    break;
                default:
                    break;
            }
        });

    }

}