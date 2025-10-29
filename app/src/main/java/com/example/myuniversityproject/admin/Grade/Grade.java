package com.example.myuniversityproject.admin.Grade;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.Grade.showAllGrade.Admin_ShowAllGrades;
import com.example.myuniversityproject.database.DatabaseHelper;

public class Grade extends AppCompatActivity {

    private EditText etUserId, etCourseCode, etGrade;
    private Button btnUpdateGrade, btnDeleteGrade,btnShowAllGrade;
    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grade);

        etUserId = findViewById(R.id.etUserId);
        etCourseCode = findViewById(R.id.etCourseCode);
        etGrade = findViewById(R.id.etGrade);
        btnUpdateGrade = findViewById(R.id.btnUpdateGrade);
        btnDeleteGrade = findViewById(R.id.btnDeleteGrade);
        btnShowAllGrade = findViewById(R.id.btnShowAllGrade);

        dbHelper = new DatabaseHelper(this);



        btnShowAllGrade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Grade.this, Admin_ShowAllGrades.class);
                startActivity(i);
            }
        });
        btnUpdateGrade.setOnClickListener(v -> updateGrade());
        btnDeleteGrade.setOnClickListener(v -> deleteGrade());

    }

    private void updateGrade() {
        String userIdStr = etUserId.getText().toString().trim();
        String courseCode = etCourseCode.getText().toString().trim();
        String grade = etGrade.getText().toString().trim();

        if (userIdStr.isEmpty() || courseCode.isEmpty() || grade.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        dbHelper.addOrUpdateGrade(userId, courseCode, grade);
        Toast.makeText(this, "Grade Updated Successfully!", Toast.LENGTH_SHORT).show();
    }

    private void deleteGrade() {
        String userIdStr = etUserId.getText().toString().trim();

        if (userIdStr.isEmpty()) {
            Toast.makeText(this, "Enter User ID to delete grades!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        boolean isDeleted = dbHelper.deleteGrade(userId);

        if (isDeleted) {
            Toast.makeText(this, "Grades Deleted Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No Grades Found!", Toast.LENGTH_SHORT).show();
        }
    }


}