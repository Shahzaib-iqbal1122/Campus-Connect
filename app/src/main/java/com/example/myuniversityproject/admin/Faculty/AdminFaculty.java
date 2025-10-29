package com.example.myuniversityproject.admin.Faculty;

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
import com.example.myuniversityproject.admin.Faculty.showAllFaculty.ShowAllProssorForAdmin;
import com.example.myuniversityproject.database.DatabaseHelper;

public class AdminFaculty extends AppCompatActivity {


    private EditText etUserId, etProfessor;
    private Button btnUpdateProfessor, btnDeleteProfessor,btnShowAllProfessor;
    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_faculty);

        etUserId = findViewById(R.id.etUserId);
        etProfessor = findViewById(R.id.etProfessor);
        btnUpdateProfessor = findViewById(R.id.btnUpdateProfessor);
        btnDeleteProfessor = findViewById(R.id.btnDeleteProfessor);
        btnShowAllProfessor = findViewById(R.id.btnShowAllProfessor);
        dbHelper = new DatabaseHelper(this);

        btnShowAllProfessor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminFaculty.this, ShowAllProssorForAdmin.class);
                startActivity(i);
            }
        });

        btnUpdateProfessor.setOnClickListener(v -> updateProfessor());
        btnDeleteProfessor.setOnClickListener(v -> deleteProfessor());

    }


    private void updateProfessor() {
        String userIdStr = etUserId.getText().toString().trim();
        String professorName = etProfessor.getText().toString().trim();

        if (userIdStr.isEmpty() || professorName.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        dbHelper.addOrUpdateProfessor(userId, professorName);
        Toast.makeText(this, "Professor Updated Successfully!", Toast.LENGTH_SHORT).show();
    }

    private void deleteProfessor() {
        String userIdStr = etUserId.getText().toString().trim();

        if (userIdStr.isEmpty()) {
            Toast.makeText(this, "Enter User ID to delete professor!", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        boolean isDeleted = dbHelper.deleteProfessor(userId);

        if (isDeleted) {
            Toast.makeText(this, "Professor Deleted Successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No Professor Found!", Toast.LENGTH_SHORT).show();
        }
    }
}