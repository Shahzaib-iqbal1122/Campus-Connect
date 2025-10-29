package com.example.myuniversityproject.functionalActivities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.bottomBarButtom.BottomProfile.BottomProfileAccount;
import com.example.myuniversityproject.bottomBarButtom.Discussion.Discussion;
import com.example.myuniversityproject.bottomBarButtom.notification.Notification;
import com.example.myuniversityproject.dashboard.BottomBar;
import com.example.myuniversityproject.dashboard.Dashboard;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.util.List;

public class StudentHub extends AppCompatActivity {

    private TextView StudentHubUserName;
    private TextView userRole;
    private ImageView StudentHubImage;


    private TextView userNameTextView;
    private ImageView profileImageView;
    private TextView userRoleTextView;

    //bottom bar
    private BottomBar bottomBar;
    private ImageView profile_icon;
    private ImageView homeicon;
    private ImageView notification_icon;
    private ImageView message_icon;
    private ImageView messageicon;

    private LinearLayout degreeLayout;
    private TextView degreeDropdown;
    private TextView bscs1, bsse1, bsit1;

    private TextView selectSemester;
    private LinearLayout semesterDropdown;

    private TextView academicSchedule;
    private LinearLayout acemedicDropdown;

    private TextView Grades;
    private LinearLayout gradesDropdown;

    private TextView facultyInfo;
    private LinearLayout facultyDropdown;


    private DatabaseHelper dbhelper;
    private int userId;


    @SuppressLint({"MissingInflatedId", "SetTextI18n", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_hub);

        profile_icon = findViewById(R.id.profile_icon);
        notification_icon = findViewById(R.id.notification_icon);
        message_icon =  findViewById(R.id.message_icon);
        homeicon = findViewById(R.id.home_icon);
        StudentHubUserName = findViewById(R.id.userName);
        bottomBar = findViewById(R.id.bottomBar);
        userRole = findViewById(R.id.userRole);
        StudentHubImage = findViewById(R.id.profileImage);

        selectSemester = findViewById(R.id.selectSemester);


        Grades = findViewById(R.id.Grades);
        gradesDropdown = findViewById(R.id.gradesDropdown);

        Grades.setOnClickListener(view -> {
            if (gradesDropdown.getVisibility() == View.VISIBLE) {
                gradesDropdown.setVisibility(View.GONE);
            } else {
                gradesDropdown.setVisibility(View.VISIBLE);
                showGrades(userId); // Load grades for the logged-in user
            }
        });


        degreeLayout = findViewById(R.id.degreeLayout);
        degreeDropdown = findViewById(R.id.degreeDropdown);

        dbhelper = new DatabaseHelper(this);


         userId = getIntent().getIntExtra("userId", -1);
        Log.d("DEBUG_USER_ID", "Received userId from Intent: " + userId);
        userRole.setText("Student-ID: " + userId);


        String userDegree = dbhelper.getUserDegree(userId);
        // Set degree text instead of "Select your degree"
        if (userDegree != null && !userDegree.isEmpty()) {
            degreeDropdown.setText("Degree: " + userDegree);
        } else {
            degreeDropdown.setText("Degree: Not Found");
        }

        selectSemester = findViewById(R.id.selectSemester);
        int semester = dbhelper.getSemesterByUserId(userId);
        selectSemester.setText("Current Semester: " + semester);


        academicSchedule = findViewById(R.id.academicSchedule);
        acemedicDropdown = findViewById(R.id.acemedicDropdown);
        academicSchedule.setOnClickListener(view -> {
            if (acemedicDropdown.getVisibility() == View.VISIBLE) {
                acemedicDropdown.setVisibility(view.GONE);
            } else {
                showSchedule(userId);
            }
        });

        facultyInfo = findViewById(R.id.facultyInfo);
        facultyDropdown = findViewById(R.id.facultyDropdown);

        facultyInfo.setOnClickListener(view -> {
            if (facultyDropdown.getVisibility() == View.VISIBLE) {
                facultyDropdown.setVisibility(View.GONE);
            } else {
                facultyDropdown.setVisibility(View.VISIBLE);
                showFaculty(userId);
            }
        });


        homeicon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(StudentHub.this, Dashboard.class);
                // Jo username aur photo abhi available hai, unko pass karo
                String currentUserName = getIntent().getStringExtra("userName");
//                String currentUserPhoto = getIntent().getStringExtra("userPhotoUrl");
                i.putExtra("userId", userId);
                if (currentUserName != null) {
                    i.putExtra("userName", currentUserName);
                }

                startActivity(i);
            }
        });

        profile_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(StudentHub.this, BottomProfileAccount.class);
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
                Intent i = new Intent(StudentHub.this, Notification.class);
                startActivity(i);
            }
        });

        message_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(StudentHub.this, Discussion.class);
                i.putExtra("userId", userId);
                Log.d("DiscussionActivity", "Received userId: " + userId);
                startActivity(i);
            }
        });

        String userName = getIntent().getStringExtra("userName");
        //set The data to the view
        if (userName != null) {
            StudentHubUserName.setText(userName);
        } else {
            StudentHubUserName.setText("Guest");
        }
        StudentHubImage.setImageResource(R.drawable.ic_profile_placeholder);

    }




    private void showSchedule(int userId) {
        List<String> scheduleList = dbhelper.getScheduleForUser(userId);
        acemedicDropdown.removeAllViews(); // ✅ Purana data hatao

        for (String schedule : scheduleList) {
            // ✅ Schedule TextView
            TextView textView = new TextView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(20, 10, 20, 10); // ✅ Har row ka gap
            textView.setLayoutParams(params);
            textView.setPadding(16, 16, 16, 16);
            textView.setText(schedule);
            textView.setTextSize(16);
            textView.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
            textView.setTextColor(ContextCompat.getColor(this, R.color.black));
            textView.setGravity(Gravity.CENTER); // ✅ Text center aligned
            textView.setBackground(ContextCompat.getDrawable(this, R.drawable.rounded_bg));


            acemedicDropdown.addView(textView);
        }

        // ✅ Dropdown ko visible karo
        acemedicDropdown.setVisibility(View.VISIBLE);
    }


    private void showFaculty(int userId) {
        // Get professors from database
        String professorsList = dbhelper.getProfessorsForUser(userId);
        facultyDropdown.removeAllViews();

        if (professorsList != null && !professorsList.isEmpty()) {
            // Split comma-separated professors and add to dropdown
             // Clear previous views

            String[] professors = professorsList.split(", ");
            for (String professor : professors) {
                TextView professorText = new TextView(this);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(20, 10, 20, 10);

                professorText.setLayoutParams(params);
                professorText.setPadding(16, 16, 16, 16);
                professorText.setText(professor);
                professorText.setTextSize(16);
                professorText.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
                professorText.setTextColor(ContextCompat.getColor(this, R.color.black));
                professorText.setGravity(Gravity.CENTER); // ✅ Text center aligned
                professorText.setBackground(ContextCompat.getDrawable(this, R.drawable.rounded_bg));

                facultyDropdown.addView(professorText);
            }
        }
    }

    public void showGrades(int userId) {
        List<String> grades = dbhelper.getGradesForUser(userId);
        gradesDropdown.removeAllViews(); // Purana data clear karo

        for (String grade : grades) {
            TextView textView = new TextView(this);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );

            params.setMargins(20, 10, 20, 10);
            textView.setLayoutParams(params);
            textView.setPadding(16, 16, 16, 16);
            textView.setText(grade);
            textView.setTextSize(16);
            textView.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
            textView.setTextColor(ContextCompat.getColor(this, R.color.black));
            textView.setGravity(Gravity.CENTER); // ✅ Text center aligned
            textView.setBackground(ContextCompat.getDrawable(this, R.drawable.rounded_bg)); // ✅ Log each added item


            gradesDropdown.addView(textView);
        }
        gradesDropdown.setVisibility(View.VISIBLE); // Dropdown show karo
    }

}
