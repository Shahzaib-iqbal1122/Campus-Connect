package com.example.myuniversityproject.admin;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AcdemicSchdule.AdminAcdemicSchdule;
import com.example.myuniversityproject.admin.AddClub.ClubDetails;
import com.example.myuniversityproject.admin.AddUser.AdminUserAdd;
import com.example.myuniversityproject.admin.Admin.AddAdminActivity;
import com.example.myuniversityproject.admin.AllProfessor.AdminShowAllProfessor;
import com.example.myuniversityproject.admin.Discussion.AdminDiscussion;
import com.example.myuniversityproject.admin.EmergencyContects.AdminAddContects;
import com.example.myuniversityproject.admin.EmergencyContects.EmergencyContactModel;
import com.example.myuniversityproject.admin.Faculty.AdminFaculty;
import com.example.myuniversityproject.admin.Grade.Grade;
import com.example.myuniversityproject.admin.Location.AdminLocationActivity;
import com.example.myuniversityproject.admin.SamesterAndDegree.SamesterAndDegree;
import com.example.myuniversityproject.admin.addEvent.EventDetails;
import com.example.myuniversityproject.admin.addNotification.addNotification;
import com.example.myuniversityproject.login.Login_Activity;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView Event,Notification,addClub,addUser,samesterandDegree,
            academicSchedule, Grades ,Faculty, logout , Discussion, EmergencyContects ,AddAdmin, location, Professor;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_dashboard);

        Event = findViewById(R.id.addEvent);
        Notification = findViewById(R.id.addnotification);
        addClub = findViewById(R.id.addClub);
        addUser = findViewById(R.id.addUser);
        samesterandDegree = findViewById(R.id.samesterandDegree);
        academicSchedule = findViewById(R.id.academicSchedule);
        Grades = findViewById(R.id.Grades);
        Faculty = findViewById(R.id.Faculty);
        Discussion = findViewById(R.id.Discussion);
        EmergencyContects = findViewById(R.id.EmergencyContects);
        logout = findViewById(R.id.logout);
        AddAdmin = findViewById(R.id.AddAdmin);
        location = findViewById(R.id.location);
        Professor = findViewById(R.id.Professor);


        AddAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AddAdminActivity.class);
                startActivity(intent);
            }
        });


        Event.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, EventDetails.class);
                startActivity(intent);
            }
        });

        Notification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, addNotification.class);
                startActivity(intent);
            }
        });

        addClub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, ClubDetails.class);
                startActivity(intent);
            }
        });

        addUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminUserAdd.class);
                startActivity(intent);
            }
        });

        samesterandDegree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, SamesterAndDegree.class);
                startActivity(intent);
            }
        });

        academicSchedule.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminAcdemicSchdule.class);
                startActivity(intent);
            }
        });

        Grades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, Grade.class);
                startActivity(intent);
            }
        });
        Faculty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminFaculty.class );
                startActivity(intent);
            }
        });

        Discussion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminDiscussion.class);
                startActivity(intent);
            }
        });

        EmergencyContects.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminAddContects.class);

                startActivity(intent);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, Login_Activity.class );
                startActivity(intent);
            }
        });

        location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminLocationActivity.class );
                startActivity(intent);
            }
        });

        Professor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminDashboardActivity.this, AdminShowAllProfessor.class);
                startActivity(intent);
            }
        });




    }
}