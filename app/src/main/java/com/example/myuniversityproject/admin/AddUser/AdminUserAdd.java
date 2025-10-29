package com.example.myuniversityproject.admin.AddUser;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AddUser.showAllUser.ShowAllUsers;
import com.example.myuniversityproject.admin.Location.AdminLocationActivity;
import com.example.myuniversityproject.database.DatabaseHelper;

public class AdminUserAdd extends AppCompatActivity {

    private EditText etUsername, etEmail, etPassword, etUser;
    private Button btnAddUser,showAllUser,btnDelete;
    private DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_user_add);

        // Initialize Views
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnAddUser = findViewById(R.id.btnAddUser);
        showAllUser = findViewById(R.id.showAllUser);
        etUser = findViewById(R.id.etUser);
        btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new DatabaseHelper(this); // Initialize Database

        showAllUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AdminUserAdd.this, ShowAllUsers.class);
                startActivity(i);
            }
        });

        // Button Click Listener
        btnAddUser.setOnClickListener(v -> addUser());
        btnDelete.setOnClickListener(v -> deleteUser());
    }

    private void deleteUser() {
        String userId = etUser.getText().toString().trim();

        if (!userId.isEmpty()) {
            int id = Integer.parseInt(userId);

            boolean deleted = dbHelper.deleteUser(id);

            if (deleted) {
                Toast.makeText(AdminUserAdd.this, "User deleted successfully", Toast.LENGTH_SHORT).show();
                etUser.setText(""); // ✅ Input clear kar dena
            } else {
                Toast.makeText(AdminUserAdd.this, "No User found with this ID", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(AdminUserAdd.this, "Please enter an ID", Toast.LENGTH_SHORT).show();
        }
    }

    private void addUser() {
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        long userId = dbHelper.addUser(username, password, email);
        if (userId != -1) {
            Toast.makeText(this, "User Added Successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Close Activity After Adding User
        } else {
            Toast.makeText(this, "Failed to Add User!", Toast.LENGTH_SHORT).show();
        }
    }
}