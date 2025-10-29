package com.example.myuniversityproject.admin.SamesterAndDegree;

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
import com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin.AdminSandD;
import com.example.myuniversityproject.database.DatabaseHelper;

public class SamesterAndDegree extends AppCompatActivity {
    private EditText etUserId, etDegree, etSemester;
    private Button btnUpdateDegree, btnUpdateSemester,btnshowAllStudents;
    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_samester_and_degree);

        etUserId = findViewById(R.id.etUserId);
        etDegree = findViewById(R.id.etDegree);
        etSemester = findViewById(R.id.etSemester);
        btnUpdateDegree = findViewById(R.id.btnUpdateDegree);
        btnUpdateSemester = findViewById(R.id.btnUpdateSemester);
        btnshowAllStudents = findViewById(R.id.btnshowAllStudents);
        dbHelper = new DatabaseHelper(this);

        btnUpdateDegree.setOnClickListener(v -> updateDegree());
        btnUpdateSemester.setOnClickListener(v -> updateSemester());

        btnshowAllStudents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(SamesterAndDegree.this, AdminSandD.class);
                startActivity(i);
            }
        });

    }

    private void updateDegree() {
        String userIdStr = etUserId.getText().toString().trim();
        String newDegree = etDegree.getText().toString().trim();

        if (userIdStr.isEmpty() || newDegree.isEmpty()) {
            Toast.makeText(this, "User ID & Degree required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        boolean success = dbHelper.updateDegree(userId, newDegree);
        if (success) {
            Toast.makeText(this, "Degree Updated Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Update Failed! Check User ID", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateSemester() {
        String userIdStr = etUserId.getText().toString().trim();
        String newSemesterStr = etSemester.getText().toString().trim();

        if (userIdStr.isEmpty() || newSemesterStr.isEmpty()) {
            Toast.makeText(this, "User ID & Semester required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        int newSemester = Integer.parseInt(newSemesterStr);
        boolean success = dbHelper.updateSemester(userId, newSemester);
        if (success) {
            Toast.makeText(this, "Semester Updated Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Update Failed! Check User ID", Toast.LENGTH_SHORT).show();
        }
    }
}