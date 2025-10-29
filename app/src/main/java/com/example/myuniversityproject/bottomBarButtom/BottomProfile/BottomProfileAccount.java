package com.example.myuniversityproject.bottomBarButtom.BottomProfile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.login.Login_Activity;

public class BottomProfileAccount extends AppCompatActivity {

    private TextView userNameTextView;
    private ImageView profileImageView;
    private TextView userRoleTextView,helpAndFaqs;
    private LinearLayout topBar;

    private TextView signOut;

    private int userId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bottom_profile_account);

        topBar = findViewById(R.id.topBar);
        userNameTextView = findViewById(R.id.userName);
        profileImageView = findViewById(R.id.profileImage);
        userRoleTextView = findViewById(R.id.userRole);
        helpAndFaqs = findViewById(R.id.helpAndFaqs);
        signOut = findViewById(R.id.signOut);

        String userName = getIntent().getStringExtra("userName");
        int userId = getIntent().getIntExtra("userId", -1);
        userRoleTextView.setText("Student-ID: " + userId);


        if (userName != null) {
            // Replace dots and underscores with spaces HERE if you want to display full name
            userName = userName.replace(".", " ").replace("_", " ");
            userNameTextView.setText(userName);
        }
            profileImageView.setImageResource(R.drawable.ic_profile_placeholder);


        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(BottomProfileAccount.this , Login_Activity.class);
                startActivity(i);
            }
        });
        helpAndFaqs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(BottomProfileAccount.this , HelpsAndFaQs.class);
                startActivity(i);
            }
        });


    }
}